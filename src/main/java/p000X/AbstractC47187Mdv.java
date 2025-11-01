package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;

/* renamed from: X.Mdv */
/* loaded from: classes9.dex */
public abstract class AbstractC47187Mdv {
    public static final AbstractC120575mF A00(FbUserSession fbUserSession, C58342jQ c58342jQ, InterstitialTrigger interstitialTrigger) {
        AbstractC93754aD.A1K(fbUserSession, c58342jQ);
        if (C18N.A1X(C22937Au9.A01((C22937Au9) C272118f.A01(82551)), 36317440297284110L) && AbstractC165637oT.A1V()) {
            throw AnonymousClass001.A0P("Must be ran on a non-UI thread!");
        }
        InterfaceC58382jU interfaceC58382jUA0S = c58342jQ.A0S(fbUserSession, interstitialTrigger);
        if (interfaceC58382jUA0S == null || !(interfaceC58382jUA0S instanceof LFj)) {
            return null;
        }
        return (AbstractC120575mF) interfaceC58382jUA0S;
    }
}
