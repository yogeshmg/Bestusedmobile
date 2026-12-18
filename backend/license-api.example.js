export default {
  async fetch(request, env) {
    const url = new URL(request.url);
    if (request.method !== 'POST') return new Response('Method Not Allowed', {status:405});
    const body = await request.json().catch(() => null);
    if (!body) return Response.json({ok:false,error:'invalid_json'}, {status:400});

    if (url.pathname === '/v1/license/activate') {
      return Response.json({
        ok:false,
        error:'NOT_CONFIGURED',
        message:'Connect this endpoint to a server-side license database before production.'
      }, {status:501});
    }

    if (url.pathname === '/v1/license/validate') {
      return Response.json({ok:false,error:'NOT_CONFIGURED'}, {status:501});
    }

    if (url.pathname === '/v1/session/create') {
      return Response.json({
        ok:false,
        error:'NOT_CONFIGURED',
        message:'Create a random one-time session token server-side with an expiry.'
      }, {status:501});
    }

    if (url.pathname === '/v1/session/read') {
      return Response.json({ok:false,error:'NOT_CONFIGURED'}, {status:501});
    }

    return Response.json({ok:false,error:'not_found'}, {status:404});
  }
};
