package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* loaded from: classes7.dex */
public final class G7T {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 0);
        String str = i != -1 ? i != 0 ? "passwordless_flow_password_create_fail" : "passwordless_flow_password_create_cancel" : "passwordless_flow_password_create_success";
        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
        FNg fNg = FNg.FACEBOOK;
        FNg fNg2 = FNg.INSTAGRAM;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "fx_sso");
        if (c62112rgA0A.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA0A, str);
            c62112rgA0A.A6X(C18M.A00(1417), C18O.A0c(str2));
            c62112rgA0A.A6X(AbstractC44809L6o.A00(562), null);
            c62112rgA0A.A5q(fNg, C18M.A00(1418));
            c62112rgA0A.A5q(fNg2, AbstractC22351AkC.A00(756));
            c62112rgA0A.Beo();
        }
    }
}
