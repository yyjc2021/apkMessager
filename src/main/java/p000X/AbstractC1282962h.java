package p000X;

/* renamed from: X.62h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1282962h {
    public static final JZA A00(C127185yz c127185yz) {
        if (c127185yz == null) {
            return null;
        }
        float f = c127185yz.A00;
        if (f <= 0.0f) {
            return null;
        }
        return new JZA(f, c127185yz.A01, c127185yz.A02, c127185yz.A06);
    }

    public static final C53V A01(C127185yz c127185yz, boolean z) {
        if (c127185yz == null) {
            return null;
        }
        if (c127185yz.A05) {
            return z ? C53U.A02(true) : C53V.A05;
        }
        float[] fArr = c127185yz.A07;
        if (fArr != null) {
            return z ? new C53V(fArr, 0.0f, false, true, true) : C53U.A03(fArr, true);
        }
        return null;
    }
}
