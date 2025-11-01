package p000X;

import com.facebook.secure.securewebview.SecureWebView;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JlR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41668JlR {
    public SecureWebView A00;
    public ListenableFuture A01;

    @NeverInline
    public static final void A00(C41668JlR c41668JlR) {
        ListenableFuture listenableFuture = c41668JlR.A01;
        if (listenableFuture != null && !listenableFuture.isDone() && !listenableFuture.isCancelled()) {
            listenableFuture.cancel(true);
        }
        c41668JlR.A01 = null;
        SecureWebView secureWebView = c41668JlR.A00;
        if (secureWebView != null) {
            secureWebView.stopLoading();
        }
    }

    public final void A01() {
        SecureWebView secureWebView = this.A00;
        if (secureWebView != null) {
            secureWebView.removeJavascriptInterface("GenericXmaYoutubePlayerWebviewJSBridge");
        }
        A00(this);
        SecureWebView secureWebView2 = this.A00;
        if (secureWebView2 != null) {
            secureWebView2.loadUrl(AbstractC44809L6o.A00(9));
            secureWebView2.setTag(null);
            secureWebView2.clearHistory();
            secureWebView2.removeAllViews();
        }
        SecureWebView secureWebView3 = this.A00;
        if (secureWebView3 != null) {
            secureWebView3.onPause();
        }
        SecureWebView secureWebView4 = this.A00;
        if (secureWebView4 != null) {
            secureWebView4.destroy();
        }
    }
}
