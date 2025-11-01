package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.4mb */
/* loaded from: classes4.dex */
public final class C100464mb {
    public final FbUserSession A00;

    public C100464mb(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    public final String A00() {
        FbUserSession fbUserSession = this.A00;
        boolean z = C1CL.A00(fbUserSession).mIsPageContext;
        if (Boolean.valueOf(z) == null || z) {
            return C18P.A0W().BGH(C18O.A0K(C1DM.A0N, ((FbUserSessionImpl) fbUserSession).A00));
        }
        return null;
    }
}
