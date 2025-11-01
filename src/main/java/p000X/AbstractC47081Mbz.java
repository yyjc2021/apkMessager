package p000X;

import android.content.Context;
import android.webkit.WebView;

/* renamed from: X.Mbz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47081Mbz {
    public static void A00(Context context) {
        try {
            WebView webView = new WebView(context);
            webView.clearCache(true);
            webView.destroy();
        } catch (Exception e) {
            C18960nH.A0H("WebKitWrapperUtil", "Failed to clear cache", e);
        }
    }
}
