package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JCT {
    public static final JWP A00(C41681s6 c41681s6, String str) {
        K4Z k4z = (K4Z) C273418w.A0D(new JTH(c41681s6).A04);
        if (k4z == null || str == null) {
            return null;
        }
        if (str.length() == 0) {
            k4z.A02.get();
            return JWP.A02;
        }
        JWP jwp = new JWP();
        jwp.A00 = null;
        jwp.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jwp;
    }
}
