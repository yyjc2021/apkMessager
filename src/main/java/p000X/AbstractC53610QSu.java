package p000X;

/* renamed from: X.QSu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53610QSu {
    public static double A00(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0.0d;
        }
        return Math.max(i, i2) / Math.min(i, i2);
    }

    public static C53992Qki A01(C53992Qki c53992Qki, C53992Qki c53992Qki2) {
        int i = c53992Qki.A02;
        int i2 = c53992Qki.A01;
        double dA00 = A00(i, i2);
        int i3 = c53992Qki2.A02;
        int i4 = c53992Qki2.A01;
        if (AbstractC50863Ofy.A00(dA00, A00(i3, i4)) <= 0.019999999552965164d) {
            return null;
        }
        if ((i - i2) * (i3 - i4) < 0) {
            c53992Qki2 = new C53992Qki(i4, i3);
        }
        float f = c53992Qki2.A01;
        float f2 = c53992Qki2.A02;
        int i5 = (int) (i * (f / f2));
        return i5 <= i2 ? new C53992Qki(i, i5) : new C53992Qki((int) (i2 * (f2 / f)), i2);
    }
}
