package com.bestmobile.usedmobile

import android.app.Activity
import android.util.Base64
import android.webkit.JavascriptInterface
import androidx.activity.ComponentActivity
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import java.io.File
import java.security.KeyStore
import java.util.concurrent.Executor
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey

class NativeBridge(private val activity: Activity) {
    private val alias = "best-used-mobile-evidence-v1"

    init { ensureKey() }

    @JavascriptInterface
    fun version(): String = "android-native-1.1"

    @JavascriptInterface
    fun biometric(): Boolean {
        val executor: Executor = ContextCompat.getMainExecutor(activity)
        BiometricPrompt(
            activity as ComponentActivity,
            executor,
            object : BiometricPrompt.AuthenticationCallback() {}
        ).authenticate(
            BiometricPrompt.PromptInfo.Builder()
                .setTitle("BEST USED MOBILE")
                .setSubtitle("Verify retailer identity")
                .setNegativeButtonText("Use PIN")
                .build()
        )
        return true
    }

    @JavascriptInterface
    fun encryptText(text: String): String {
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, key())
        val ct = cipher.doFinal(text.toByteArray(Charsets.UTF_8))
        return Base64.encodeToString(cipher.iv, Base64.NO_WRAP) + ":" +
               Base64.encodeToString(ct, Base64.NO_WRAP)
    }

    @JavascriptInterface
    fun storeEvidence(id: String, base64Payload: String): Boolean = try {
        val raw = Base64.decode(base64Payload, Base64.DEFAULT)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, key())
        val encrypted = cipher.iv + cipher.doFinal(raw)
        val dir = File(activity.filesDir, "evidence").apply { mkdirs() }
        File(dir, safe(id) + ".bin").writeBytes(encrypted)
        true
    } catch (_: Exception) { false }

    private fun safe(v: String) = v.replace(Regex("[^A-Za-z0-9._-]"), "_")

    private fun ensureKey() {
        if (!hasKey()) {
            val kg = KeyGenerator.getInstance("AES", "AndroidKeyStore")
            kg.init(256)
            kg.generateKey()
        }
    }

    private fun hasKey(): Boolean = try {
        val ks = KeyStore.getInstance("AndroidKeyStore")
        ks.load(null)
        ks.containsAlias(alias)
    } catch (_: Exception) { false }

    private fun key(): SecretKey {
        val ks = KeyStore.getInstance("AndroidKeyStore")
        ks.load(null)
        return (ks.getEntry(alias, null) as KeyStore.SecretKeyEntry).secretKey
    }
}
