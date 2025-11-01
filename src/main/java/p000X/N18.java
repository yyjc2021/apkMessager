package p000X;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.webview.model.PaymentsWebViewParams;
import com.facebook.webview.FacebookWebViewDoNotUse;
import com.google.common.collect.ImmutableList;
import java.util.Stack;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes9.dex */
public final class N18 {
    public Context A00;
    public FrameLayout A01;
    public ProgressBar A02;
    public C43Z A03;
    public C4BJ A04;
    public AnonymousClass497 A05;
    public FbUserSession A06;
    public C0M4 A07;
    public C0M4 A08;
    public N0J A09;
    public C47826Mot A0A;
    public PaymentsWebViewParams A0B;
    public Stack A0C;

    public static void A00(N18 n18) {
        Stack stack = n18.A0C;
        if (stack.empty()) {
            return;
        }
        WebView webView = (WebView) stack.pop();
        webView.setVisibility(8);
        n18.A01.removeView(webView);
        webView.loadUrl("about:blank");
        webView.setTag(null);
        webView.clearHistory();
        webView.removeAllViews();
        webView.onPause();
        webView.destroy();
    }

    public FacebookWebViewDoNotUse A01(FbUserSession fbUserSession, String str) {
        ImmutableList immutableListA00;
        FacebookWebViewDoNotUse facebookWebViewDoNotUse = new FacebookWebViewDoNotUse(this.A00, null);
        facebookWebViewDoNotUse.setWebChromeClient(new LJ9(fbUserSession, this, str));
        facebookWebViewDoNotUse.setWebViewClient(new LJD(facebookWebViewDoNotUse, this));
        facebookWebViewDoNotUse.setFocusable(true);
        facebookWebViewDoNotUse.setFocusableInTouchMode(true);
        WebSettings settings = facebookWebViewDoNotUse.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setSupportMultipleWindows(true);
        AbstractC44815L6u.A14(settings);
        CookieManager.getInstance().setAcceptThirdPartyCookies(facebookWebViewDoNotUse, true);
        String str2 = this.A04.Ax1().mSessionCookiesString;
        if (str2 != null && (immutableListA00 = this.A03.A00(str2)) != null) {
            AbstractC871243m.A00(this.A00, ".facebook.com", immutableListA00, (ScheduledExecutorService) this.A07.get(), 0);
            this.A05.Cs5();
        }
        this.A0C.push(facebookWebViewDoNotUse);
        this.A01.addView(facebookWebViewDoNotUse);
        return facebookWebViewDoNotUse;
    }
}
