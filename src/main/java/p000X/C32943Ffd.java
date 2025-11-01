package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Locale;

/* renamed from: X.Ffd */
/* loaded from: classes7.dex */
public final class C32943Ffd {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public C33008Fhj A06;
    public C40331pT A07;

    public void A00(FbUserSession fbUserSession) {
        if (fbUserSession != null) {
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(this.A03);
            C28051Cd c28051Cd = C30721Ph.A05;
            if (fbSharedPreferencesA0Q.Ac7(c28051Cd, false)) {
                String str = ((FbUserSessionImpl) fbUserSession).A00;
                String strBGI = C18N.A0Q(this.A03).BGI(C30721Ph.A04, "");
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strBGI)) {
                    return;
                }
                String strA04 = ((C30841Pv) C272118f.A01(65570)).A04(C1QL.A2V);
                if (strA04 == null) {
                    strA04 = "";
                }
                C24750yX.A0G(this.A01.get(), 1);
                String upperCase = strA04.toUpperCase(Locale.US);
                C24750yX.A0J(strBGI, upperCase);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("login_user_id", str);
                graphQlQueryParamSetA0U.A06("logout_user_id", strBGI);
                graphQlQueryParamSetA0U.A06("family_device_id", upperCase);
                C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0U, new C84803wu(C30787Eby.class, "MsgrDeviceStatus", null, null, "fbandroid", 85139703, 0, 2032860907L, 2032860907L, false, true)));
                C1E6.A0C(this.A02, EDM.A00(this, 2), c2ahA00);
                C18P.A0V(this.A03).putBoolean(c28051Cd, false);
            }
        }
    }
}
