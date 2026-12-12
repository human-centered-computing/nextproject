import assert from 'node:assert/strict';
import {createServer} from 'node:http';
import {generateKeyPairSync, sign, randomUUID, createPrivateKey} from 'node:crypto';
import {writeFileSync, readFileSync} from 'node:fs';

const institution='a5bbb209-9809-5982-b8a2-293ab3fd986b';
const otherInstitution='e3c47f83-f16b-5b3f-9275-6171d708ce03';
const feedback='17e82b19-ac13-4a3b-ad3b-7f3568ea745f';
const issuer='https://identity.example.invalid/realms/placeholder-only';
const app='http://nextproject:8103';
const audience='nextproject-api';
const keypath='/tmp/fixture-private.pem', kid='fixture-key';

if (process.argv[2] === 'serve') {
  const {publicKey, privateKey} = generateKeyPairSync('rsa',{modulusLength:2048});
  writeFileSync(keypath,privateKey.export({type:'pkcs8',format:'pem'}),{mode:0o600});
  const jwk={...publicKey.export({format:'jwk'}),kid,use:'sig'};
  createServer((req,res) => {
    const send=(s,b)=>res.writeHead(s,{'content-type':'application/json'}).end(JSON.stringify(b));
    if (req.method==='GET' && req.url==='/jwks') return send(200,{keys:[jwk]});
    if (req.method==='GET' && req.url==='/api/nextvoice/integration/feedback/'+feedback &&
        req.headers.authorization?.startsWith('Bearer ')) return send(200,{
          institutionId:institution, feedbackId:feedback, version:7
        });
    return send(404,{});
  }).listen(19090,'0.0.0.0');
} else if (process.argv[2] === 'check') {
  const priv=createPrivateKey(readFileSync(keypath));
  const now=()=>Math.floor(Date.now()/1000);
  const enc=o=>Buffer.from(JSON.stringify(o)).toString('base64url');
  function token({tenant=institution, aud=audience, roles=['nextproject.view','nextproject.create']}={}) {
    const data=enc({alg:'RS256',kid})+'.'+enc({
      sub:'synthetic-project-role',iss:issuer,aud:[aud],exp:now()+120,
      institution_id:tenant,realm_access:{roles},azp:'nextlife-web'
    });
    return data+'.'+sign('RSA-SHA256',Buffer.from(data),priv).toString('base64url');
  }
  async function call(path,expected,{bearer,body,idempotencyKey}={}) {
    const h={}; if(bearer) h.authorization='Bearer '+bearer;
    if(idempotencyKey) h['idempotency-key']=idempotencyKey;
    if(body!==undefined) h['content-type']='application/json';
    const r=await fetch(app+path,{method:body===undefined?'GET':'POST',headers:h,redirect:'error',
      signal:AbortSignal.timeout(5000),body:body===undefined?undefined:JSON.stringify(body)});
    assert.equal(r.status,expected,path+' status');
    const raw=await r.text();
    return raw ? JSON.parse(raw) : null;
  }
  let ready=false;
  for(let i=0;i<60;i++){
    try{const h=await call('/actuator/health',200);if(h.status==='UP'){ready=true;break;}}catch{}
    await new Promise(r=>setTimeout(r,1000));
  }
  assert(ready,'production app health and PostgreSQL readiness');
  const uri='/api/nextproject/projects', signed=token(),
    read=token({roles:['nextproject.view']}), wrongTenant=token({tenant:otherInstitution});
  await call(uri,401);
  await call(uri,401,{bearer:token({aud:'other-synthetic-api'})});
  await call(uri,403,{bearer:wrongTenant});
  await call(uri,403,{bearer:token({roles:[]})});
  const draft={
    title:'Synthetic scoped project',problem:'Only a synthetic CI workflow fixture',
    baseline:'No personal data',expectedBenefit:'Verify exact product candidate',
    feedbackId:feedback,reason:'Summarize a verified fictional source'
  };
  const key=randomUUID();
  await call(uri,403,{bearer:read,body:draft,idempotencyKey:key});
  const created=await call(uri,201,{bearer:signed,body:draft,idempotencyKey:key});
  assert.equal(created.status,'DRAFT');
  assert.equal(created.creation_origin,'NEXTVOICE');
  assert.equal(created.feedbackLinks.length,1);
  assert.equal(created.feedbackLinks[0].feedback_id,feedback);
  assert.equal(created.feedbackLinks[0].source_version,7);
  const replay=await call(uri,200,{bearer:signed,body:draft,idempotencyKey:key});
  assert.equal(replay.id,created.id);
  await call(uri,409,{bearer:signed,body:{...draft,title:'Invalid changed replay'},idempotencyKey:key});
  await call(uri,403,{bearer:signed,body:{...draft,feedbackId:randomUUID()},idempotencyKey:randomUUID()});
  const rows=await call(uri,200,{bearer:read});
  assert.equal(rows.length,1);
  assert.equal(rows[0].id,created.id);
  console.log('Real pinned product: PostgreSQL startup, mandatory JWT scope, synthetic versioned source linkage, idempotent single draft and isolation passed. No live systems.');
} else throw new Error('expected serve or check');
