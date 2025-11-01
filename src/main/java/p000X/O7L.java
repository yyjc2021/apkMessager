package p000X;

import android.webkit.PermissionRequest;
import com.facebook.browser.lite.BrowserLiteWebChromeClient;

/* loaded from: classes9.dex */
public final class O7L implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteWebChromeClient$6$1";
    public final /* synthetic */ NQi A00;

    public O7L(NQi nQi) {
        this.A00 = nQi;
    }

    @Override // java.lang.Runnable
    public void run() {
        NQi nQi = this.A00;
        BrowserLiteWebChromeClient browserLiteWebChromeClient = (BrowserLiteWebChromeClient) nQi.A00;
        if (browserLiteWebChromeClient.A0L) {
            ((PermissionRequest) nQi.A03).grant((String[]) nQi.A02);
            browserLiteWebChromeClient.A0L = false;
        }
    }
}
