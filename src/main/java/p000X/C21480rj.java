package p000X;

import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* renamed from: X.0rj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C21480rj {
    public final WebChromeClient A00 = new WebChromeClient();

    public boolean A00(ConsoleMessage consoleMessage) {
        C24750yX.A0G(consoleMessage, 0);
        return this.A00.onConsoleMessage(consoleMessage);
    }

    public boolean A01(WebView webView, String str, String str2, JsResult jsResult) {
        C24750yX.A0I(webView, str);
        C24750yX.A0J(str2, jsResult);
        return this.A00.onJsConfirm(webView, str, str2, jsResult);
    }
}
