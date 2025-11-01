package p000X;

import android.webkit.PermissionRequest;
import com.facebook.browser.lite.BrowserLiteWebChromeClient;

/* loaded from: classes9.dex */
public final class O7J implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteWebChromeClient$4$1";
    public final /* synthetic */ NQU A00;

    public O7J(NQU nqu) {
        this.A00 = nqu;
    }

    @Override // java.lang.Runnable
    public void run() {
        NQU nqu = this.A00;
        BrowserLiteWebChromeClient browserLiteWebChromeClient = (BrowserLiteWebChromeClient) nqu.A00;
        if (browserLiteWebChromeClient.A0L) {
            ((PermissionRequest) nqu.A02).deny();
            browserLiteWebChromeClient.A0L = false;
        }
    }
}
