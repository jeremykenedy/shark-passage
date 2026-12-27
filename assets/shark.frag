precision highp float;
varying vec3 local,world,norm;
varying vec2 surface;
uniform float time,species,brightness;
void main(){
 vec3 n=normalize(norm);float upper=smoothstep(-.16,.20,local.y);
 vec3 skin=mix(vec3(.75,.81,.78),vec3(.20,.29,.33),upper);
 if(species<.5){skin=mix(vec3(.38,.56,.57),vec3(.09,.24,.29),upper);
 vec2 cells=local.xz*11.;float spots=1.-smoothstep(.11,.19,length(fract(cells)-.5));skin+=spots*.14*upper*surface.x;}
 if(species>1.5&&species<2.5)skin*=.85;
 float gills=0.;for(int k=0;k<5;k++){
 float gx=.93+float(k)*.11;
 float slit=(local.x-gx+.10*local.y*local.y)*92.;gills+=exp(-slit*slit)*smoothstep(.28,.4,abs(local.z))*(1.-smoothstep(.27,.44,abs(local.y)));
 }
 skin*=1.-.50*clamp(gills,0.,1.)*surface.x;
 float eye=length((local.xy-vec2(1.83,.13))*vec2(1.2,2.));
 if(eye<.10&&abs(local.z)>.10&&surface.x>.5){
 skin=mix(vec3(.008,.013,.019),skin,smoothstep(.065,.10,eye));
 float glint=length((local.xy-vec2(1.85,.15))*vec2(1.2,2.));
 skin+=vec3(.8,.9,1.)*(1.-smoothstep(.008,.023,glint));}

 float mouthHeight=-.24+.12*(local.x-1.65)+.035*(local.x-2.)*(local.x-2.);
 float lip=abs(local.y-mouthHeight);
 float mouth=(1.-smoothstep(.010,.022,lip))*smoothstep(1.48,1.62,local.x)*(1.-smoothstep(2.34,2.45,local.x));
 if(abs(local.z)>.05)skin*=1.-.66*mouth*surface.x;
 float nostril=length((local.xy-vec2(2.24,.025))*vec2(2.,3.));
 if(nostril<.035&&abs(local.z)>.10)skin*=.32;
 float grain=fract(sin(dot(local.xz*480.,vec2(12.9898,78.233)))*43758.5453);
 skin*=.99+.015*grain;
 vec3 l=normalize(vec3(-.4,1.,1.));
 float diffuse=.48+.69*abs(dot(n,l));
 float fresnel=pow(1.-abs(n.z),3.);
 float caustic=pow(max(0.,sin(local.x*8.+time*.43)+sin(local.z*12.-time*.27))*.5,10.)*.28;
 float sheen=pow(max(0.,dot(reflect(-l,n),vec3(0.,0.,1.))),28.)*.16;
 vec3 color=skin*(diffuse+caustic)+vec3(.05,.16,.20)*fresnel+vec3(.5,.7,.8)*sheen;
 float fog=1.-exp(-max(0.,-world.z)*.055);
 color=mix(color,vec3(.015,.105,.16),fog);
 gl_FragColor=vec4(color*brightness,1.);
}
