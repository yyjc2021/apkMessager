package p000X;

import android.graphics.RuntimeShader;
import android.net.Uri;
import android.os.Build;

/* renamed from: X.BrL */
/* loaded from: classes6.dex */
public final class C25154BrL extends C1H4 {
    public final float A00;
    public final float A01;
    public final int A02;
    public final C45441zC A03;

    public C25154BrL(C45441zC c45441zC, float f, float f2, int i) {
        this.A00 = f;
        this.A01 = f2;
        this.A03 = c45441zC;
        this.A02 = i;
    }

    private final C25268BtO A05(C45441zC c45441zC) {
        return new C25268BtO(new RuntimeShader("\n        uniform float2 iResolution; \n        uniform float iTime; \n        uniform shader background;\n\n        // Create a 2x2 rotation matrix for a given angle a (in radians).\n        mat2 RotationMatrix(float a)\n        {\n            float s = sin(a);\n            float c = cos(a);\n            return mat2(c, -s, s, c);\n        }\n        // Generate a pseudo-random hash value from a 2D point p.\n        vec2 hash( vec2 p )\n        {\n            // sine function and a large constant to ensure a wide range.\n            p = vec2( dot(p,vec2(2127.1,81.17)), dot(p,vec2(1269.5,283.37)) );\n          return fract(sin(p)*78642.2211);\n        }\n        // Compute Perlin-like noise at point p.\n        float noise( in vec2 p )\n        {\n            vec2 i = floor( p );\n            vec2 f = fract( p );\n          \n          vec2 u = f*f*(3.0-2.0*f);\n            float n = mix( mix( dot( -1.0+2.0*hash( i + vec2(0.0,0.0) ), f - vec2(0.0,0.0) ), \n                                dot( -1.0+2.0*hash( i + vec2(1.0,0.0) ), f - vec2(1.0,0.0) ), u.x),\n                          mix( dot( -1.0+2.0*hash( i + vec2(0.0,1.0) ), f - vec2(0.0,1.0) ), \n                                dot( -1.0+2.0*hash( i + vec2(1.0,1.0) ), f - vec2(1.0,1.0) ), u.x), u.y);\n          return 0.5 + 0.15*n;\n        }\n        vec4 main(vec2 fragCoord) \n        {\n            // Coordinate Normalization and Aspect Ratio Adjustment\n            vec2 uv = fragCoord/iResolution.xy;\n            float ratio = iResolution.x / iResolution.y;\n            vec2 tuv = uv;\n            tuv -= .5;\n            \n            // Rotate with noise\n            float processing = smoothstep(0.0, 1.0, iTime * 0.5);\n            float rotationCoefficient = processing * 0.04 + (1.0 - processing) * 0.18; //this is 0.02 in idle state, and 0.08 when proccessing\n            float degree = noise(vec2(iTime*.1, tuv.x*tuv.y))+iTime*rotationCoefficient; \n            tuv.y *= 1./ratio;\n            tuv *= RotationMatrix(radians((degree-1.5)*720.+180.));\n            tuv.y *= ratio;\n            \n            // Defining mix colors\n            vec3 colorBlue = vec3(0, .474, .925);\n            vec3 colorGreen = vec3(.372, .980, .756);\n            vec3 colorPink = vec3(.988, .568, .854);\n            vec3 colorPurple = vec3(0.278, 0, .866);\n            \n            //trying different mixes of folds and colors\n            vec3 layer1 = mix(colorPurple, colorGreen, smoothstep(-.3, .2, (tuv*RotationMatrix(radians(-5.))).x));\n            vec3 layer2 = mix(colorPink, colorBlue, smoothstep(-.3, .2, (tuv*RotationMatrix(radians(-5.))).x));\n            \n            vec3 colorComp = mix(layer1, layer2, smoothstep(.5, -.3, tuv.y));\n            \n            // final mix\n            return vec4(colorComp,1.0);\n        }\n        "), c45441zC, this);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0F;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c2gd, 1));
        C28u c28u = C28u.CENTER;
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0d, num2, c28u, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Uri uriA0F = AbstractC93734aB.A0F(((C54652c6) C3FZ.A00).A00.A02);
        C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num, c2gd, 1), num2, c28u, 1);
        long jA04 = AbstractC22352AkD.A04(this.A00);
        C29X c29xA00 = C61682qx.A00(c29xA0N, num2, zA1b ? 1 : 0, jA04);
        Integer num3 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num3, zA1b ? 1 : 0, jA04);
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC165627oS.A1H(new C5LK(null, uriA0F, null, null, -3355444, "ai_bot", "theme_sparkle", 1.0f, -1, true), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA002);
        C45441zC c45441zC = this.A03;
        if (c45441zC != null) {
            C29X c29xA0N2 = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num, c2gd, 1), num2, c28u, 1);
            long jA042 = AbstractC22352AkD.A04(this.A01);
            C29X c29xA003 = C61682qx.A00(C61682qx.A00(c29xA0N2, num2, zA1b ? 1 : 0, jA042), num3, zA1b ? 1 : 0, jA042);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            if (Build.VERSION.SDK_INT >= 33) {
                c1gbA0F = A05(c45441zC);
            } else {
                C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V2);
                c53eA0L.A2S(AbstractC22360AkL.A0M(this.A02));
                C53G c53gA0P = AbstractC165627oS.A0P();
                ((HTF) c53gA0P).A05 = C53V.A05;
                c53gA0P.A0M = true;
                AbstractC165617oR.A18(c53eA0L, c53gA0P);
                c53eA0L.A1o(c28u);
                c53eA0L.A0V(1.0f);
                AbstractC22354AkF.A1F(c53eA0L, "AIBotImageLoadingComponent");
                c53eA0L.A0N();
                c1gbA0F = AbstractC22352AkD.A0F(c53eA0L);
                C24750yX.A0C(c1gbA0F);
            }
            AbstractC165627oS.A1H(c1gbA0F, c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        }
        return C2H5.A0C(c41681s6, c2h4A0V, c29xA01);
    }
}
