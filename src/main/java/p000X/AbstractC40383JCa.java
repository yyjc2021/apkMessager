package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JCa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40383JCa {
    public static final J49 A00(float f, float f2, int i, int i2, boolean z) {
        float f3;
        float f4;
        boolean zA1T = C18O.A1T((f2 > f ? 1 : (f2 == f ? 0 : -1)));
        if (zA1T) {
            f3 = f / 2.0f;
            f4 = f2 - f;
        } else {
            f3 = f2 / 2.0f;
            f4 = f - f2;
        }
        float f5 = f4 / 2.0f;
        float f6 = i2 * ((2.0f * f3) / i);
        float f7 = f6 - f3;
        if (!zA1T) {
            f7 += f5;
        }
        float f8 = 3.0f * f3;
        if (!zA1T) {
            f8 += f5;
        }
        float f9 = f8 - f6;
        float f10 = zA1T ? f5 + f3 : f3;
        if (z) {
            f7 = f9;
        }
        J49 j49 = new J49();
        j49.A00 = f3;
        j49.A01 = f7;
        j49.A02 = f10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j49;
    }
}
