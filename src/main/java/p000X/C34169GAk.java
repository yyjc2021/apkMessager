package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.GAk */
/* loaded from: classes7.dex */
public final class C34169GAk {
    public boolean A00;
    public final C273418w A03 = C273318u.A00(65552);
    public final C273418w A01 = C273518x.A00(147502);
    public final C273418w A02 = C18N.A0L();

    public final boolean A00() {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A03);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A02);
        C28051Cd c28051Cd = AbstractC33631Fsq.A00;
        AbstractC22360AkL.A1B(this.A01, fbUserSessionA04);
        return fbSharedPreferencesA0B.Ac7(c28051Cd, C18N.A1X(C1CO.A08(), 2342159912641507222L));
    }
}
