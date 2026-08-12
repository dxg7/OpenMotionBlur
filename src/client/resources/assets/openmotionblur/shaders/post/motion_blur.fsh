#version 330

uniform sampler2D InSampler;
uniform sampler2D PrevSampler;

in vec2 texCoord;

layout(std140) uniform SamplerInfo {
    vec2 OutSize;
    vec2 InSize;
};

layout(std140) uniform BlurCfg {
    float BlendFactor;
};

out vec4 fragColor;

void main() {
    vec4 cur = texture(InSampler, texCoord);
    vec4 prev = texture(PrevSampler, texCoord);
    float blend = clamp(BlendFactor, 0.0, 0.99);
    vec3 curLin = pow(cur.rgb, vec3(2.2));
    vec3 prevLin = pow(prev.rgb, vec3(2.2));
    vec3 outLin = mix(curLin, prevLin, blend);
    fragColor = vec4(pow(outLin, vec3(1.0 / 2.2)), 1.0);
}
