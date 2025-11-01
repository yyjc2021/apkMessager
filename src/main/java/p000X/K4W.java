package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.video.subtitles.request.SubtitleDialog;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;

/* loaded from: classes8.dex */
public final class K4W implements CallerContextable {
    public static final CallerContext A0B = CallerContext.A06(K4W.class);
    public static final String __redex_internal_original_name = "MediaSyncOverflowMenuHelper";
    public Context A00;
    public JB9 A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public SubtitleDialog A0A;

    public static final void A00(Context context, FbUserSession fbUserSession, K4W k4w, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam = new MessengerInAppBrowserLaunchParam(null, EnumC93794aH.A1V, MessengerInAppBrowserLaunchParam.A0I, null, null, null, null, null, null, false, true);
        GTB gtb = (GTB) C273418w.A0D(k4w.A08);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        gtb.A0E(context, uriA04, fbUserSession, messengerInAppBrowserLaunchParam);
        C118295hQ c118295hQ = (C118295hQ) C273418w.A0D(k4w.A04);
        FbUserSession fbUserSession2 = C19p.A07;
        C118295hQ.A00(C273418w.A04(c118295hQ.A03), c118295hQ, "reporting_flow_launched");
    }
}
