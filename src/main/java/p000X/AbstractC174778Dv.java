package p000X;

/* renamed from: X.8Dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC174778Dv {
    public static C174378Ce A00(C174378Ce c174378Ce, int i, int i2) {
        float f = c174378Ce.A00;
        float f2 = c174378Ce.A01;
        int i3 = (int) (i * (f / f2));
        return i3 <= i2 ? new C174378Ce(i, i3) : new C174378Ce((int) (i2 * (f2 / f)), i2);
    }

    public static C174378Ce A01(C174378Ce c174378Ce, C174378Ce c174378Ce2) {
        if (A02(c174378Ce, c174378Ce2)) {
            return null;
        }
        int i = c174378Ce.A01;
        int i2 = c174378Ce.A00;
        int i3 = c174378Ce2.A01;
        int i4 = c174378Ce2.A00;
        if ((i - i2) * (i3 - i4) < 0) {
            c174378Ce2 = new C174378Ce(i4, i3);
        }
        return A00(c174378Ce2, i, i2);
    }

    public static boolean A02(C174378Ce c174378Ce, C174378Ce c174378Ce2) {
        double dMax = (c174378Ce.A01 == 0 || c174378Ce.A00 == 0) ? 0.0d : Math.max(r2, r0) / Math.min(r2, r0);
        int i = c174378Ce2.A01;
        int i2 = c174378Ce2.A00;
        return Math.abs(dMax - ((i == 0 || i2 == 0) ? 0.0d : ((double) Math.max(i, i2)) / ((double) Math.min(i, i2)))) <= 0.019999999552965164d;
    }
}
