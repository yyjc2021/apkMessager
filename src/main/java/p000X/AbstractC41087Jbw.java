package p000X;

/* renamed from: X.Jbw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41087Jbw {
    public static final double A00(JYM jym) {
        if (!A01(jym)) {
            return -1.0d;
        }
        double d = jym.A02;
        if (d == 0.0d && jym.A03 == 0.0d) {
            return -1.0d;
        }
        return JDK.A00(jym.A00, jym.A01, d, jym.A03);
    }

    public static final boolean A01(JYM jym) {
        C24750yX.A0G(jym, 0);
        return (jym.A00 == 0.0d && jym.A01 == 0.0d) ? false : true;
    }
}
