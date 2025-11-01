package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7XX */
/* loaded from: classes4.dex */
public final class C7XX {
    public JKR A00;

    public static C7XX A00(FbUserSession fbUserSession) {
        JKR jkr = (JKR) C1Y5.A00("com_facebook_messaging_montage_composer_plugins_interfaces_fbhomebase_MontageFbHomebaseLauncherSpec", "All", new Object[]{fbUserSession});
        C7XX c7xx = new C7XX();
        c7xx.A00 = jkr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7xx;
    }
}
