package p000X;

import android.webkit.WebView;

/* loaded from: classes9.dex */
public final class OC9 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverWebView$QuicksilverWebViewClient$willRetry$1";
    public final /* synthetic */ WebView A00;
    public final /* synthetic */ M17 A01;

    public OC9(WebView webView, M17 m17) {
        this.A01 = m17;
        this.A00 = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M17 m17 = this.A01;
        m17.A00++;
        WebView webView = this.A00;
        if (webView.isShown() && m17.A01 == 0) {
            webView.reload();
        }
    }
}
