package p000X;

/* renamed from: X.Mah, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47014Mah {
    public static final NLg A00() {
        NLg nLg;
        NLg nLg2 = NLg.A06;
        if (nLg2 != null) {
            return nLg2;
        }
        synchronized (NLg.A05) {
            nLg = NLg.A06;
            if (nLg == null) {
                nLg = new NLg();
                NLg.A06 = nLg;
            }
        }
        return nLg;
    }
}
