#extension GL_OES_EGL_image_external : require
precision highp float;
varying vec2 uv;
uniform samplerExternalOES clip;
uniform mat4 videoMatrix;
uniform float water,brightness,zoom,shade;
void main(){
    vec2 lens=(uv-.5)/zoom+.5;
    vec2 pixel=(videoMatrix*vec4(lens,0.,1.)).xy;
    vec3 sampleColor=texture2D(clip,pixel).rgb;
    float luminance=dot(sampleColor,vec3(.2126,.7152,.0722));
    // Preserve surface highlights and shade the deeper water.
    float depth=1.-smoothstep(.42,.92,luminance);
    vec3 graded=sampleColor;
    if(water>1.5){
        graded=mix(graded,vec3(sampleColor.r*.86+.04*luminance,sampleColor.g*.78,sampleColor.b*1.09+.04),depth);
    } else if(water>.5){
        graded=mix(graded,vec3(sampleColor.r*.89,sampleColor.g*1.07+.025,sampleColor.b*.83+.1*sampleColor.g),depth);
    }
    vec2 center=uv*2.-1.;
    float edge=1.-shade*smoothstep(.25,1.95,dot(center,center));
    gl_FragColor=vec4(graded*brightness*edge,1.);
}
