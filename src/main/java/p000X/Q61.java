package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class Q61 {
    public static final C52835PuE A00(Exception exc) {
        Integer num = C0RG.A01;
        C52835PuE c52835PuE = new C52835PuE();
        c52835PuE.A0A = num;
        c52835PuE.A03 = 0;
        c52835PuE.A01 = 0;
        c52835PuE.A02 = 0;
        c52835PuE.A07 = 0L;
        c52835PuE.A06 = 0;
        c52835PuE.A04 = 0;
        c52835PuE.A08 = 0L;
        c52835PuE.A05 = 0;
        c52835PuE.A09 = exc;
        c52835PuE.A00 = -1.0d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52835PuE;
    }
}
