package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes11.dex */
public abstract class TST {
    public static final long A00(float[] fArr, long j) {
        if (fArr.length < 16) {
            return j;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[3];
        float f4 = fArr[4];
        float f5 = fArr[5];
        float f6 = fArr[7];
        float f7 = fArr[12];
        float f8 = fArr[13];
        float f9 = fArr[15];
        float fA01 = AbstractC36439HSu.A01(j);
        float fA04 = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
        float fA012 = 1.0f / (AbstractC56224RyX.A01(f3, fA01, f6, fA04) + f9);
        if ((Float.floatToRawIntBits(fA012) & Integer.MAX_VALUE) >= 2139095040) {
            fA012 = 0.0f;
        }
        return AbstractC56226RyZ.A0S((AbstractC56224RyX.A01(f, fA01, f4, fA04) + f7) * fA012, fA012 * (AbstractC56224RyX.A01(f2, fA01, f5, fA04) + f8));
    }

    public static final void A01(C57317SlG c57317SlG, float[] fArr) {
        if (fArr.length >= 16) {
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[3];
            float f4 = fArr[4];
            float f5 = fArr[5];
            float f6 = fArr[7];
            float f7 = fArr[12];
            float f8 = fArr[13];
            float f9 = fArr[15];
            float f10 = c57317SlG.A01;
            float f11 = c57317SlG.A03;
            float f12 = c57317SlG.A02;
            float f13 = c57317SlG.A00;
            float f14 = f3 * f10;
            float f15 = f6 * f11;
            float f16 = 1.0f / ((f14 + f15) + f9);
            if ((Float.floatToRawIntBits(f16) & Integer.MAX_VALUE) >= 2139095040) {
                f16 = 0.0f;
            }
            float f17 = f * f10;
            float f18 = f4 * f11;
            float f19 = (f17 + f18 + f7) * f16;
            float f20 = f2 * f10;
            float f21 = f5 * f11;
            float f22 = f16 * (f20 + f21 + f8);
            float f23 = f6 * f13;
            float f24 = 1.0f / ((f14 + f23) + f9);
            if ((Float.floatToRawIntBits(f24) & Integer.MAX_VALUE) >= 2139095040) {
                f24 = 0.0f;
            }
            float f25 = f4 * f13;
            float f26 = (f17 + f25 + f7) * f24;
            float f27 = f5 * f13;
            float f28 = (f20 + f27 + f8) * f24;
            float f29 = f3 * f12;
            float f30 = 1.0f / ((f29 + f15) + f9);
            float f31 = (Float.floatToRawIntBits(f30) & Integer.MAX_VALUE) < 2139095040 ? f30 : 0.0f;
            float f32 = f * f12;
            float f33 = (f32 + f18 + f7) * f31;
            float f34 = f2 * f12;
            float f35 = f31 * (f34 + f21 + f8);
            float f36 = 1.0f / ((f29 + f23) + f9);
            float f37 = (Float.floatToRawIntBits(f36) & Integer.MAX_VALUE) < 2139095040 ? f36 : 0.0f;
            float f38 = (f32 + f25 + f7) * f37;
            float f39 = f37 * (f34 + f27 + f8);
            c57317SlG.A01 = Math.min(f19, Math.min(f26, Math.min(f33, f38)));
            c57317SlG.A03 = Math.min(f22, Math.min(f28, Math.min(f35, f39)));
            c57317SlG.A02 = Math.max(f19, Math.max(f26, Math.max(f33, f38)));
            c57317SlG.A00 = Math.max(f22, Math.max(f28, Math.max(f35, f39)));
        }
    }

    public static final void A02(float[] fArr) {
        if (fArr.length >= 16) {
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 1.0f;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 1.0f;
            fArr[11] = 0.0f;
            fArr[12] = 0.0f;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 1.0f;
        }
    }

    public static /* synthetic */ float[] A03() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }
}
