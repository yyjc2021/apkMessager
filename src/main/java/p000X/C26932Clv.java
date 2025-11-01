package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Clv */
/* loaded from: classes6.dex */
public final class C26932Clv {
    public TA4 A00;

    public static C26932Clv A00(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC36308HNj interfaceC36308HNj, String str, String str2) {
        TA4 ta4 = (TA4) C1Y5.A00("com_facebook_messaging_messengerprefs_plugins_interfaces_privacysettings_settingitems_PrivacySettingsItemInterfaceSpec", str, new Object[]{fbUserSession, context, lifecycleOwner, interfaceC36308HNj, str2});
        C26932Clv c26932Clv = new C26932Clv();
        c26932Clv.A00 = ta4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c26932Clv;
    }
}
