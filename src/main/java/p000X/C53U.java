package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.53U, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C53U {
    public static final C53V A00(float f) {
        return new C53V(null, f, false, false, false);
    }

    public static final C53V A01(float f, float f2, float f3, float f4) {
        float[] fArr = new float[8];
        fArr[0] = f;
        AbstractC93764aE.A1D(fArr, f, f2, f3, f4);
        return new C53V(fArr, 0.0f, false, false, false);
    }

    @NeverInline
    public static final C53V A02(boolean z) {
        return new C53V(null, 0.0f, true, z, true);
    }

    public static final C53V A03(float[] fArr, boolean z) {
        return new C53V(fArr, 0.0f, false, z, false);
    }
}
