package com.facebook.messaging.accountlogin.plugins.autologin.inboxlifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.neue.nux.acctlogin.AccountSSOAutoLoginCardFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC28041Cc;
import p000X.AbstractC47218MeR;
import p000X.C0X0;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C4JC;

/* loaded from: classes2.dex */
public final class SSOAutoLoginInboxLifecycleImplementation {
    public static final C28051Cd A09;
    public static final C28051Cd A0A;
    public static final C28051Cd A0B;
    public static final C28051Cd A0C;
    public static final C28051Cd A0D;
    public static final C28051Cd A0E;
    public static final C28051Cd A0F;
    public AccountSSOAutoLoginCardFragment A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C0X0 A08;

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A04;
        C4JC c4jcA06 = c28051Cd.A06("reached_neue_activity/");
        C24750yX.A0C(c4jcA06);
        A0D = (C28051Cd) c4jcA06;
        C4JC c4jcA062 = c28051Cd.A06("sso_auto_logged_in/");
        C24750yX.A0C(c4jcA062);
        A0E = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("oauth_auto_logged_in/");
        C24750yX.A0C(c4jcA063);
        A0B = (C28051Cd) c4jcA063;
        C4JC c4jcA064 = c28051Cd.A06("oauth_switcher_add_account_auto_logged_in/");
        C24750yX.A0C(c4jcA064);
        A0C = (C28051Cd) c4jcA064;
        C4JC c4jcA065 = c28051Cd.A06("is_multi_sso_auto_login/");
        C24750yX.A0C(c4jcA065);
        A09 = (C28051Cd) c4jcA065;
        C4JC c4jcA066 = c28051Cd.A06("navigate_to_chat_thread_info/");
        C24750yX.A0C(c4jcA066);
        A0A = (C28051Cd) c4jcA066;
        C4JC c4jcA067 = c28051Cd.A06("trigger_bcf_info/");
        C24750yX.A0C(c4jcA067);
        A0F = (C28051Cd) c4jcA067;
    }

    public SSOAutoLoginInboxLifecycleImplementation(Context context, C0X0 c0x0, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c0x0, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A01 = context;
        this.A08 = c0x0;
        this.A02 = fbUserSession;
        this.A05 = C273518x.A00(65663);
        this.A03 = C273318u.A01(context, 16682);
        this.A06 = C273318u.A00(67863);
        this.A07 = C273318u.A00(131822);
        this.A04 = C273318u.A00(67725);
    }

    @NeverInline
    public static final void A00(SSOAutoLoginInboxLifecycleImplementation sSOAutoLoginInboxLifecycleImplementation, String str, String str2, boolean z, boolean z2) {
        String str3;
        User userA0Y = C18P.A0Y();
        if (userA0Y == null || (str3 = userA0Y.A0a.displayName) == null) {
            return;
        }
        AccountSSOAutoLoginCardFragment accountSSOAutoLoginCardFragmentA00 = AbstractC47218MeR.A00(null, str3, userA0Y.A17, str2, z, z2);
        accountSSOAutoLoginCardFragmentA00.A0x(sSOAutoLoginInboxLifecycleImplementation.A08, str);
        sSOAutoLoginInboxLifecycleImplementation.A00 = accountSSOAutoLoginCardFragmentA00;
    }

    public static final boolean A01(SSOAutoLoginInboxLifecycleImplementation sSOAutoLoginInboxLifecycleImplementation, C28051Cd c28051Cd) {
        return ((FbSharedPreferences) sSOAutoLoginInboxLifecycleImplementation.A05.A00.get()).Ac7(c28051Cd, false);
    }
}
