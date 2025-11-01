package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import java.util.Collections;
import java.util.Locale;

/* renamed from: X.3J3 */
/* loaded from: classes2.dex */
public final class C3J3 {
    public final C273418w A00 = C18N.A0L();

    public final synchronized void A00(FbUserSession fbUserSession, User user) {
        String[] strArr;
        String str;
        if (!C18N.A1V(C1DO.A0A, C1CO.A0B(fbUserSession, 0), 36310491039203712L)) {
            C0M4 c0m4 = this.A00.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
            C28061Ce c28061Ce = C117645fy.A00;
            if (!fbSharedPreferencesA0R.Ac7(c28061Ce, false)) {
                C1CP c1cp = new C1CP();
                c1cp.A02(user);
                User user2 = new User(c1cp);
                String str2 = user2.A18;
                if (str2 != null && !XplatRemoteAsset.UNKNOWN.equals(str2) && !"unset_or_unrecognized_enum_value".equals(str2)) {
                    if (user2.A2E) {
                        if (user2.A1z) {
                            strArr = new String[1];
                            str = "deactivated_allowed_on_messenger";
                        } else {
                            boolean z = user2.A2A;
                            strArr = new String[1];
                            str = z ? "messenger_only_deactivated" : "messenger_only_confirmed";
                        }
                        strArr[0] = str;
                    } else {
                        strArr = new String[]{"facebook_confirmed", "facebook_pending"};
                    }
                    C08060Dl c08060Dl = new C08060Dl(strArr.length);
                    Collections.addAll(c08060Dl, strArr);
                    Locale locale = Locale.getDefault();
                    C24750yX.A0C(locale);
                    String lowerCase = str2.toLowerCase(locale);
                    C24750yX.A0C(lowerCase);
                    if (!c08060Dl.contains(lowerCase)) {
                        C18960nH.A0N("MessengerAccountStatusVerificationUtil", "validateLoggedInUserStatus: local status is inconsistent, expectedAccountStatuses=%s, localAccountStatus=%s", c08060Dl, str2);
                        C18P.A14(c0m4, c28061Ce, true);
                    }
                }
            }
        }
    }
}
