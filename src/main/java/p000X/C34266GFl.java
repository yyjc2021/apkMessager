package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.GFl */
/* loaded from: classes7.dex */
public final class C34266GFl {
    public static C30242EEp A00(Context context, FbUserSession fbUserSession, C2B8 c2b8) {
        C30242EEp c30242EEp = new C30242EEp();
        c30242EEp.A00 = context;
        c30242EEp.A01 = fbUserSession;
        c30242EEp.A0L = c2b8;
        C35295Gpc c35295Gpc = new C35295Gpc(c30242EEp);
        c30242EEp.A0K = c35295Gpc;
        c30242EEp.A0M = new C30239EEm();
        c30242EEp.A0N = new C33902Fxr(c30242EEp);
        c30242EEp.A0R = AnonymousClass001.A0w();
        c30242EEp.A0A = C273318u.A01(context, 16740);
        c30242EEp.A0H = C273518x.A00(16744);
        c30242EEp.A0D = C273318u.A01(context, 66044);
        c30242EEp.A0E = ECG.A0H();
        c30242EEp.A09 = C273318u.A01(context, 99214);
        c30242EEp.A0B = C273318u.A01(context, 99880);
        c30242EEp.A0C = C273318u.A01(context, 99242);
        c30242EEp.A0F = C273318u.A01(context, 99163);
        C32944Ffe c32944Ffe = (C32944Ffe) C273418w.A0D(C273318u.A01(context, 99170));
        c32944Ffe.A00(fbUserSession, context);
        c30242EEp.A0J = c32944Ffe;
        c30242EEp.A0G = C273518x.A00(67655);
        c30242EEp.A06 = C273318u.A01(context, 99426);
        G8W g8w = (G8W) C272118f.A01(98562);
        c30242EEp.A05 = AbstractC29061Hl.A00(context, fbUserSession, 99156);
        c30242EEp.A03 = C273318u.A01(context, 99294);
        c30242EEp.A02 = C273518x.A00(16431);
        c30242EEp.A08 = C273318u.A01(context, 66216);
        c30242EEp.A07 = C27791Ba.A00(context, 99241);
        c30242EEp.A04 = C273318u.A01(context, 99197);
        g8w.A00.A03(AbstractC93734aB.A1C(c35295Gpc));
        if (c2b8 == C2B8.A0S || c2b8 == C2B8.A0W) {
            c30242EEp.A0P = ((C5TV) C1C7.A02(context, fbUserSession, 49281)).A0G.A02;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c30242EEp;
    }
}
