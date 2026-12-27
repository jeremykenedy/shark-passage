attribute vec3 point;
attribute vec3 normal;
attribute vec2 material;
uniform mat4 model, viewProjection;
uniform float time, phase;
varying vec3 local, world, norm;
varying vec2 surface;
void main() {
    vec3 p=point;
    float tail=clamp((-p.x+.4)/3.5,0.,1.);
    float turn=sin(time*2.05+phase+tail*3.2)*tail*tail*.44;
    p.z+=turn;
    p.y+=sin(time*.8+phase)*.025;
    local=point;world=(model*vec4(p,1.)).xyz;
    norm=normalize((model*vec4(normal,0.)).xyz);
    surface=material;
    gl_Position=viewProjection*vec4(world,1.);
}
