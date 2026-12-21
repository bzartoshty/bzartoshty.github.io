const key='rummy-shell-v1',root=self.registration.scope;
const page=root+'index.html',assets=[page,root+'manifest.webmanifest',root+'rummy-icon.png'];
self.addEventListener('install',e=>e.waitUntil(caches.open(key).then(c=>c.addAll(assets)).then(()=>self.skipWaiting())));
self.addEventListener('activate',e=>e.waitUntil(self.clients.claim()));
self.addEventListener('message',e=>{if(e.data==='check')e.waitUntil(caches.open(key).then(c=>c.match(page)).then(r=>{if(r)e.source.postMessage('cached')}))});
self.addEventListener('fetch',e=>{
 const u=new URL(e.request.url);u.search='';const url=u.href===root?page:u.href;
 if(e.request.method!=='GET'||!assets.includes(url))return;
 e.respondWith((async()=>{const cache=await caches.open(key);
 try{const r=await fetch(e.request,{cache:'no-cache'});if(!r.ok)throw Error();try{await cache.put(url,r.clone())}catch{}return r}
 catch{return await cache.match(url)||Response.error()}})());
});