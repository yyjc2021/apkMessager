package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.CwF */
/* loaded from: classes6.dex */
public final class C27502CwF {
    public final C273418w A00 = C18N.A0L();
    public final C273418w A01 = C273318u.A00(68092);

    public final boolean A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 69567);
        if (!((C36711iD) C273418w.A0D(this.A01)).A04(fbUserSession) || ((C35331fn) c29931LmA0L.get()).A00 != EnumC28201Db.A02) {
            return false;
        }
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A00);
        C28051Cd c28051Cd = C23A.A0S;
        C24750yX.A0D(c28051Cd);
        return !fbSharedPreferencesA0B.Ac7(c28051Cd, false);
    }
}
