package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.browser.MessengerBrowserLiteCallbackService;
import com.facebook.privacy.zone.policy.ZonePolicy;

/* loaded from: classes9.dex */
public final class ODW implements Runnable {
    public static final String __redex_internal_original_name = "MessengerBrowserLiteCallbackService$BrowserLiteCallbackImpl$onResume$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessengerBrowserLiteCallbackService A01;
    public final /* synthetic */ boolean A02;

    public ODW(FbUserSession fbUserSession, MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService, boolean z) {
        this.A01 = messengerBrowserLiteCallbackService;
        this.A00 = fbUserSession;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A01;
        NDY ndy = messengerBrowserLiteCallbackService.A0H;
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A02;
        MessengerBrowserLiteCallbackService.DummyBrowserActivity dummyBrowserActivity = messengerBrowserLiteCallbackService.A07;
        if (dummyBrowserActivity != null) {
            C24750yX.A0G(fbUserSession, 0);
            if (NDY.A01()) {
                ZonePolicy zonePolicy = ZonePolicy.A07;
                String strA0Y = AnonymousClass001.A0Y(ndy);
                C24750yX.A0C(strA0Y);
                AbstractC130916Dv.A03(new NyC(dummyBrowserActivity, fbUserSession, ndy, z), zonePolicy, strA0Y);
            } else {
                NDY.A00(dummyBrowserActivity, fbUserSession, ndy, z);
            }
            C1GO c1go = messengerBrowserLiteCallbackService.A0D;
            MessengerBrowserLiteCallbackService.DummyBrowserActivity dummyBrowserActivity2 = messengerBrowserLiteCallbackService.A07;
            if (dummyBrowserActivity2 != null) {
                c1go.A0G(dummyBrowserActivity2);
                return;
            }
        }
        C24750yX.A0O("dummyBrowserActivity");
        throw C0RU.createAndThrow();
    }
}
