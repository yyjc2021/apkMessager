package p000X;

/* renamed from: X.HYl */
/* loaded from: classes8.dex */
public abstract class AbstractC36558HYl {
    public static final EB3 A00(Integer num) {
        EB3 c59145Tj9;
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        if (iA0E == 1) {
            c59145Tj9 = new C59145Tj9();
        } else if (iA0E == 2) {
            c59145Tj9 = new C59146TjA();
        } else {
            if (iA0E != 0) {
                throw C18N.A16();
            }
            c59145Tj9 = new KGW();
        }
        return c59145Tj9;
    }
}
