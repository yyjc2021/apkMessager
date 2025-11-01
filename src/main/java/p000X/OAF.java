package p000X;

import android.webkit.WebView;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes9.dex */
public final class OAF implements Runnable {
    public static final String __redex_internal_original_name = "IABJSUnifiedJSBridge$unregisterWebView$1";
    public final /* synthetic */ WebView A00;
    public final /* synthetic */ NLg A01;

    public OAF(WebView webView, NLg nLg) {
        this.A01 = nLg;
        this.A00 = webView;
    }

    @Override // java.lang.Runnable
    public void run() {
        NLg nLg = this.A01;
        WeakHashMap weakHashMap = nLg.A03;
        WebView webView = this.A00;
        ORB orb = (ORB) weakHashMap.get(webView);
        if (orb != null) {
            try {
                ((C48912NdE) orb).A00.remove();
            } catch (Throwable unused) {
            }
        }
        weakHashMap.remove(webView);
        if (weakHashMap.isEmpty()) {
            nLg.A00 = null;
            nLg.A04.clear();
            ExecutorService executorService = nLg.A02;
            if (executorService != null) {
                executorService.shutdown();
            }
        }
        webView.removeJavascriptInterface("iabjs_unified_bridge");
    }
}
