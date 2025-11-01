package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1bb */
/* loaded from: classes2.dex */
public final class C33271bb {
    public final C273418w A00;
    public final C28061Ce A01;

    public C33271bb(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = C273518x.A00(65663);
        this.A01 = C28061Ce.A01.A03(AbstractC33181bR.A01, ((FbUserSessionImpl) fbUserSession).A00);
    }

    public final Integer A00() {
        String strBGH = ((FbSharedPreferences) this.A00.A00.get()).BGH(this.A01);
        if (strBGH == null) {
            strBGH = "MDS_SHARED_PREFERENCES_DEFAULT_VALUE";
        }
        for (Integer num : AbstractC33281bc.A00) {
            if (C24750yX.areEqual(AbstractC33281bc.A00(num), strBGH)) {
                return num;
            }
        }
        return C0RG.A0N;
    }
}
