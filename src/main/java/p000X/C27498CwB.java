package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;

/* renamed from: X.CwB */
/* loaded from: classes6.dex */
public final class C27498CwB {
    public final C273418w A01 = C273518x.A00(98449);
    public final C273418w A00 = AbstractC22354AkF.A0T();

    public final void A00(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 0);
        GTB gtb = (GTB) C273418w.A0D(this.A00);
        InterfaceC76523fT interfaceC76523fTA01 = ((C32051Xu) C273418w.A0D(this.A01)).A01();
        C24750yX.A0C(interfaceC76523fTA01);
        Uri uriBuild = interfaceC76523fTA01.B0i().appendEncodedPath("settings/security_login/sessions/").build();
        C24750yX.A0C(uriBuild);
        gtb.A0E(context, uriBuild, fbUserSession, new MessengerInAppBrowserLaunchParam(null, EnumC93794aH.A03, new MessengerWebViewParams(null, null, 0.0d, true, false, false, true, false, false, true), null, null, null, null, null, null, false, false));
    }
}
