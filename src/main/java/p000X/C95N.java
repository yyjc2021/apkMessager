package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.95N */
/* loaded from: classes5.dex */
public final class C95N {
    public final FbUserSession A00;

    public C95N(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    public static final void A00(C72M c72m, ThreadKey threadKey) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_1lc_feature_collapse");
        if (c62112rgA0A.isSampled()) {
            C193419As c193419As = null;
            if (threadKey != null) {
                c193419As = new C193419As();
                AbstractC93764aE.A0s(c193419As, threadKey, C18O.A0g(threadKey));
                c193419As.A01(AbstractC202359ip.A00(threadKey, true), "type");
            }
            AbstractC93754aD.A18(c72m, c193419As, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(C72M c72m, ThreadKey threadKey, int i, int i2) {
        C152787Cp c152787Cp;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_1lc_feature_open");
        if (c62112rgA0A.isSampled()) {
            if (threadKey != null) {
                c152787Cp = new C152787Cp();
                AbstractC93764aE.A0s(c152787Cp, threadKey, C18O.A0g(threadKey));
                c152787Cp.A01(AbstractC202359ip.A00(threadKey, true), "type");
            } else {
                c152787Cp = null;
            }
            AbstractC93754aD.A18(c72m, c152787Cp, c62112rgA0A);
            if (i2 != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA0A, "stage", i2);
            } else {
                c62112rgA0A.A7f("stage", null);
            }
            c62112rgA0A.A7f("feature_sessionid", C18O.A0e());
            C62112rg.A07(c62112rgA0A, "screen_orientation", i == 2 ? 1 : 2);
            c62112rgA0A.A7f("extra", "tap_in_thread");
            AbstractC93734aB.A1M(c62112rgA0A, null);
            c62112rgA0A.Beo();
        }
    }
}
