package p000X;

/* renamed from: X.0Bw */
/* loaded from: classes.dex */
public abstract class AbstractC07690Bw {
    public static final Object A00 = new Object();

    public static final Object A00(C0AF c0af, int i) {
        Object obj;
        int iA00 = AbstractC10900Sa.A00(c0af.A02, c0af.A00, i);
        if (iA00 < 0 || (obj = c0af.A03[iA00]) == A00) {
            return null;
        }
        return obj;
    }

    public static final void A01(C0AF c0af) {
        int i = c0af.A00;
        int[] iArr = c0af.A02;
        Object[] objArr = c0af.A03;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != A00) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        c0af.A01 = false;
        c0af.A00 = i2;
    }
}
