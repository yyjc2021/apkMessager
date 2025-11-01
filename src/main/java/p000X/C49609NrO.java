package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.neue.nux.phoneconfirmation.RequestCodeFragment;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;

/* renamed from: X.NrO */
/* loaded from: classes9.dex */
public final class C49609NrO implements InterfaceC44299KuK {
    public final /* synthetic */ RequestCodeFragment A00;

    public C49609NrO(RequestCodeFragment requestCodeFragment) {
        this.A00 = requestCodeFragment;
    }

    @Override // p000X.InterfaceC44299KuK
    public void Bvi() {
        RequestCodeFragment requestCodeFragment = this.A00;
        MW0 mw0 = requestCodeFragment.A02;
        FbUserSession fbUserSession = requestCodeFragment.A00;
        Context contextA04 = AbstractC44810L6p.A04(requestCodeFragment, fbUserSession);
        EnumC93794aH enumC93794aH = EnumC93794aH.A1G;
        MessengerWebViewParams messengerWebViewParams = new MessengerWebViewParams(null, null, 0.0d, false, false, false, true, false, false, true);
        ((GTB) mw0.A05.get()).A0E(contextA04, ((C32051Xu) mw0.A06.get()).A01().B0i().appendPath("help").appendPath("251747795694485").appendQueryParameter("ref", "qp").build(), fbUserSession, new MessengerInAppBrowserLaunchParam(null, enumC93794aH, messengerWebViewParams, null, null, null, null, null, null, false, false));
    }
}
