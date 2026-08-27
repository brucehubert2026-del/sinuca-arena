const c=document.getElementById('table'),ctx=c.getContext('2d');const W=c.width,H=c.height,R=14;
const pockets=[[22,22],[W/2,17],[W-22,22],[22,H-22],[W/2,H-17],[W-22,H-22]];
const colors=['#fff','#f4cf37','#2878c8','#d93b35','#873fc2','#e88a22','#159447','#70411f','#111','#e0a51b','#3988cf','#bd302b','#934ec4','#d56d18','#159f82','#777'];
let balls=[],drag=false,start=null,aim=null,moving=false,client=null;
function reset(){balls=[{x:270,y:H/2,vx:0,vy:0,n:0,col:'#fff'}];let n=1,sx=790,sy=H/2;for(let row=0;row<5;row++)for(let j=0;j<=row;j++){balls.push({x:sx+row*27,y:sy+(j-row/2)*30,vx:0,vy:0,n:n,col:colors[n]});n++}}
function draw(){ctx.clearRect(0,0,W,H);ctx.fillStyle='#116238';ctx.fillRect(0,0,W,H);ctx.strokeStyle='#75492b';ctx.lineWidth=30;ctx.strokeRect(15,15,W-30,H-30);
ctx.fillStyle='#061b10';pockets.forEach(p=>{ctx.beginPath();ctx.arc(p[0],p[1],25,0,Math.PI*2);ctx.fill()});
balls.forEach(b=>{ctx.beginPath();ctx.arc(b.x,b.y,R,0,Math.PI*2);ctx.fillStyle=b.col;ctx.fill();ctx.strokeStyle='#ffffff88';ctx.stroke();if(b.n){ctx.fillStyle='#fff';ctx.font='10px Arial';ctx.textAlign='center';ctx.fillText(b.n,b.x,b.y+3)}});
if(drag&&aim){ctx.beginPath();ctx.moveTo(balls[0].x,balls[0].y);ctx.lineTo(balls[0].x+(start.x-aim.x)*1.5,balls[0].y+(start.y-aim.y)*1.5);ctx.strokeStyle='#fff9';ctx.lineWidth=3;ctx.stroke()}}
function physics(){moving=false;for(const b of balls){b.x+=b.vx;b.y+=b.vy;b.vx*=.985;b.vy*=.985;if(Math.hypot(b.vx,b.vy)>.06)moving=true;if(b.x<R+28||b.x>W-R-28)b.vx*=-.9;if(b.y<R+28||b.y>H-R-28)b.vy*=-.9;b.x=Math.max(R+28,Math.min(W-R-28,b.x));b.y=Math.max(R+28,Math.min(H-R-28,b.y))}
for(let i=0;i<balls.length;i++)for(let j=i+1;j<balls.length;j++){let a=balls[i],b=balls[j],dx=b.x-a.x,dy=b.y-a.y,d=Math.hypot(dx,dy);if(d&&d<2*R){let nx=dx/d,ny=dy/d,p=(a.vx-b.vx)*nx+(a.vy-b.vy)*ny;if(p>0){a.vx-=p*nx;a.vy-=p*ny;b.vx+=p*nx;b.vy+=p*ny}}}draw();if(moving)requestAnimationFrame(physics)}
function pos(e){const r=c.getBoundingClientRect();return{x:(e.clientX-r.left)*W/r.width,y:(e.clientY-r.top)*H/r.height}}
c.addEventListener('pointerdown',e=>{let p=pos(e),b=balls[0];if(!moving&&Math.hypot(p.x-b.x,p.y-b.y)<45){drag=true;start=p;aim=p;c.setPointerCapture(e.pointerId);draw()}});
c.addEventListener('pointermove',e=>{if(drag){aim=pos(e);draw()}});
c.addEventListener('pointerup',e=>{if(!drag)return;drag=false;let p=pos(e),b=balls[0];b.vx=(start.x-p.x)*.085;b.vy=(start.y-p.y)*.085;physics();send('SHOT',JSON.stringify({x:b.vx,y:b.vy}))});
function send(type,payload){if(client&&client.connected)client.send('/app/game',{},JSON.stringify({roomId:window.ROOM_ID,type,payload}))}
if(window.Stomp){let socket=new SockJS('/ws');client=Stomp.over(socket);client.debug=null;client.connect({},()=>{client.subscribe('/topic/room/'+window.ROOM_ID,m=>{let x=JSON.parse(m.body);if(x.type==='SHOT'&&x.payload){let v=JSON.parse(x.payload);balls[0].vx=v.x;balls[0].vy=v.y;physics()};document.getElementById('gameStatus').textContent='Partida em andamento';});document.getElementById('gameStatus').textContent='Online • aguardando tacada';});}
reset();draw();