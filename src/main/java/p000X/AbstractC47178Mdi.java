package p000X;

import android.os.Bundle;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.messaging.accountswitch.fragment.SsoDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Mdi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47178Mdi {
    public static final SsoDialogFragment A00(FirstPartySsoSessionInfo firstPartySsoSessionInfo, MigColorScheme migColorScheme, String str, boolean z, boolean z2) {
        C24750yX.A0G(migColorScheme, 4);
        SsoDialogFragment ssoDialogFragment = new SsoDialogFragment();
        ssoDialogFragment.A04 = z;
        ssoDialogFragment.A1a(migColorScheme);
        Bundle bundleA0G = C18N.A0G();
        String str2 = firstPartySsoSessionInfo.A08;
        bundleA0G.putString("sso_uid", str2);
        String str3 = firstPartySsoSessionInfo.A06;
        if ((str3 != null && str3.length() != 0 && !str3.equals(str2)) || str == null || str.length() == 0) {
            str = str3;
        }
        bundleA0G.putString("sso_user_name", str);
        bundleA0G.putString("sso_token", firstPartySsoSessionInfo.A05);
        bundleA0G.putBoolean("sso_auto_login", z2);
        ssoDialogFragment.setArguments(bundleA0G);
        return ssoDialogFragment;
    }
}
