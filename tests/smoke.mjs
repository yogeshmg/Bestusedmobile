import fs from 'node:fs';

const app = fs.readFileSync('app.js', 'utf8');
const index = fs.readFileSync('index.html', 'utf8');
const customer = fs.readFileSync('customer.html', 'utf8');

const requiredFunctions = [
  'wizard','showStep','collect','nextStep','prevStep','saveRecord',
  'recordDeclaration','createCustomerSession','activateLicense',
  'biometricVerify','evPut'
];

for (const name of requiredFunctions) {
  if (!new RegExp('(?:function|const)\\s+' + name + '\\b').test(app)) {
    throw new Error('Missing required function: ' + name);
  }
}

for (const id of ['newPurchase','customerSession','modal','modalBody','closeModal','lockBtn','unlockBtn','records','search']) {
  if (!index.includes('id="' + id + '"')) throw new Error('Missing index element: ' + id);
}

if (!app.includes("document.querySelectorAll('[data-tool]')")) {
  throw new Error('Daily tools event binding is missing');
}

if (app.includes("form.id+'-declaration.webm'")) {
  throw new Error('Declaration filename uses unset form.id');
}

if (!customer.includes('const tests=[') || !customer.includes('session')) {
  throw new Error('Customer inspection page smoke check failed');
}

console.log('BEST USED MOBILE smoke checks passed');
