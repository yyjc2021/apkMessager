package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;

/* renamed from: X.Cve */
/* loaded from: classes6.dex */
public final class C27470Cve {
    public final C273418w A00 = AbstractC22354AkF.A0T();

    public final void A00(Context context, FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        ((GTB) C273418w.A0D(this.A00)).A0E(context, AbstractC22356AkH.A0A(new Uri.Builder().scheme("https").authority("m.facebook.com").appendPath("mcom_uot"), "target_id", str), fbUserSession, new MessengerInAppBrowserLaunchParam(null, EnumC93794aH.A1V, new MessengerWebViewParams(null, null, 1.0d, false, false, false, true, false, false, true), null, null, null, null, null, null, false, false));
    }
}
