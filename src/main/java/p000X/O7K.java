package p000X;

import android.webkit.PermissionRequest;
import com.facebook.browser.lite.BrowserLiteWebChromeClient;

/* loaded from: classes9.dex */
public final class O7K implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteWebChromeClient$5$1";
    public final /* synthetic */ DialogInterfaceOnClickListenerC48741NQe A00;

    public O7K(DialogInterfaceOnClickListenerC48741NQe dialogInterfaceOnClickListenerC48741NQe) {
        this.A00 = dialogInterfaceOnClickListenerC48741NQe;
    }

    @Override // java.lang.Runnable
    public void run() {
        DialogInterfaceOnClickListenerC48741NQe dialogInterfaceOnClickListenerC48741NQe = this.A00;
        BrowserLiteWebChromeClient browserLiteWebChromeClient = (BrowserLiteWebChromeClient) dialogInterfaceOnClickListenerC48741NQe.A00;
        if (browserLiteWebChromeClient.A0L) {
            ((PermissionRequest) dialogInterfaceOnClickListenerC48741NQe.A02).deny();
            browserLiteWebChromeClient.A0L = false;
        }
    }
}
