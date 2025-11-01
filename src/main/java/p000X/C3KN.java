package p000X;

import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.3KN, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3KN {
    public static final C3BT A00() {
        C60742pC c60742pC = (C60742pC) C272118f.A01(16889);
        C60762pE c60762pE = (C60762pE) C272118f.A01(16890);
        boolean zA1U = AnonymousClass001.A1U(C272118f.A01(16881));
        C18P.A1I(c60742pC, c60762pE);
        C3BT c3bt = new C3BT();
        c3bt.A00 = c60742pC;
        c3bt.A01 = c60762pE;
        c3bt.A02 = zA1U;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3bt;
    }

    public static final C3BA A01() {
        C60312oR c60312oR = (C60312oR) C272118f.A01(16888);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16429);
        C18P.A1I(c60312oR, executorService);
        C3BA c3ba = new C3BA();
        c3ba.A00 = c60312oR;
        c3ba.A01 = executorService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3ba;
    }
}
