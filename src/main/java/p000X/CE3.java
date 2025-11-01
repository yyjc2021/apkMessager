package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;

/* loaded from: classes6.dex */
public final class CE3 extends C23029Avi {
    public Context A00;
    public Uri A01;
    public C273418w A02;

    @Override // p000X.C23029Avi, android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        super.onClick(view);
        Context context = view.getContext();
        ((GTB) C273418w.A0D(this.A02)).A0E(context, this.A01, AbstractC165637oT.A0G(context), new MessengerInAppBrowserLaunchParam(null, EnumC93794aH.A1V, new MessengerWebViewParams(null, null, 1.0d, false, false, false, true, false, false, true), null, null, null, null, null, null, false, false));
    }
}
