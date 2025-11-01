package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.endtoend.EndToEnd;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.5Tm */
/* loaded from: classes4.dex */
public final class C113365Tm {
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A02 = C273318u.A00(68481);
    public final C273418w A00 = C273318u.A00(67734);

    public final boolean A00(FbUserSession fbUserSession) {
        FbSharedPreferences fbSharedPreferencesA0B;
        String str;
        C28081Cg c28081Cg;
        C28061Ce c28061Ce;
        C24750yX.A0G(fbUserSession, 0);
        if (EndToEnd.isRunningEndToEndTest()) {
            return false;
        }
        C273418w.A0G(this.A02);
        if (C113375Tn.A03(fbUserSession) && C18N.A1X(C273418w.A09(this.A00), 36314927744427114L)) {
            fbSharedPreferencesA0B = C273418w.A0B(this.A01);
            str = ((FbUserSessionImpl) fbUserSession).A00;
            c28081Cg = C28061Ce.A01;
            c28061Ce = AbstractC113395Tp.A01;
        } else {
            fbSharedPreferencesA0B = C273418w.A0B(this.A01);
            str = ((FbUserSessionImpl) fbUserSession).A00;
            c28081Cg = C28061Ce.A01;
            c28061Ce = AbstractC113395Tp.A04;
        }
        return !fbSharedPreferencesA0B.Ac7(c28081Cg.A03(c28061Ce, str), false);
    }
}
