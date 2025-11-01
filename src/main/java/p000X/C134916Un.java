package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;

/* renamed from: X.6Un */
/* loaded from: classes4.dex */
public final class C134916Un {
    public final C273418w A00 = C273318u.A00(101283);

    private final void A00(Context context, FbUserSession fbUserSession, String str, String str2) {
        GTB gtb = (GTB) C273418w.A0D(this.A00);
        Uri uriA0G = AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/trust/afro/?reportable_ent_token=%s&initial_action=%s&story_location=%s", str, SXZ.A0E, str2));
        GJM gjm = new GJM(MessengerInAppBrowserLaunchParam.A0H);
        gjm.A03 = EnumC93794aH.A0W;
        gjm.A04 = new MessengerWebViewParams(null, null, 0.0d, false, false, false, false, false, false, true);
        gtb.A0E(context, uriA0G, fbUserSession, new MessengerInAppBrowserLaunchParam(gjm));
    }

    public final void A01(Context context, FbUserSession fbUserSession, String str) {
        AbstractC93764aE.A13(fbUserSession, context, str);
        A00(context, fbUserSession, str, "marketplace_messenger_report_buyer");
    }

    public final void A02(Context context, FbUserSession fbUserSession, String str) {
        AbstractC93764aE.A13(fbUserSession, context, str);
        A00(context, fbUserSession, str, "marketplace_messenger_report_seller");
    }
}
