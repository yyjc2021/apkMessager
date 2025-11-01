package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class GDF {
    public final C273418w A00 = C18N.A0L();

    public final C109295Ay A00(FbUserSession fbUserSession, MigColorScheme migColorScheme, String str) {
        AbstractC93764aE.A13(fbUserSession, str, migColorScheme);
        if (A02(fbUserSession, str)) {
            return C109295Ay.A00(migColorScheme);
        }
        return null;
    }

    public final void A01(FbUserSession fbUserSession, HNJ hnj, String str) {
        boolean zA1a = AbstractC22361AkM.A1a(fbUserSession, hnj, str);
        String str2 = C1CL.A01(fbUserSession).mUserId;
        if (str2 != null) {
            C28051Cd c28051CdA03 = C23A.A03(((FbUserSessionImpl) fbUserSession).A00, str2, str);
            C24750yX.A0C(c28051CdA03);
            C18P.A14(this.A00.A00, c28051CdA03, zA1a);
            hnj.DJX();
        }
    }

    public final boolean A02(FbUserSession fbUserSession, String str) {
        C18O.A1K(fbUserSession, 0, str);
        String str2 = C1CL.A01(fbUserSession).mUserId;
        if (str2 == null) {
            return false;
        }
        C24750yX.A0C(C23A.A03(((FbUserSessionImpl) fbUserSession).A00, str2, str));
        return !C273418w.A0B(this.A00).Ac7(r1, false);
    }
}
