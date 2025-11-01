package p000X;

import android.view.View;
import com.facebook.browser.lite.chrome.container.DefaultBrowserLiteChrome;

/* renamed from: X.Nb9, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48796Nb9 implements View.OnClickListener {
    public final /* synthetic */ DefaultBrowserLiteChrome A00;

    public ViewOnClickListenerC48796Nb9(DefaultBrowserLiteChrome defaultBrowserLiteChrome) {
        this.A00 = defaultBrowserLiteChrome;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(-186133053);
        InterfaceC50561OYr interfaceC50561OYr = this.A00.A06;
        if (interfaceC50561OYr == null) {
            i = 1130789444;
        } else {
            interfaceC50561OYr.AGK(1, null);
            i = 630973611;
        }
        C0DX.A0B(i, iA05);
    }
}
