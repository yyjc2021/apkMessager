package p000X;

import android.os.Message;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.webview.model.PaymentsWebViewParams;
import com.facebook.proxygen.TraceFieldType;
import java.util.Stack;

/* loaded from: classes9.dex */
public final class LJ9 extends WebChromeClient {
    public final FbUserSession A00;
    public final String A01;
    public final /* synthetic */ N18 A02;

    public LJ9(FbUserSession fbUserSession, N18 n18, String str) {
        this.A02 = n18;
        this.A00 = fbUserSession;
        this.A01 = str;
    }

    @Override // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView) {
        N18 n18 = this.A02;
        Stack stack = n18.A0C;
        if (webView == (stack.empty() ? null : stack.peek())) {
            N18.A00(n18);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        C47826Mot c47826Mot = this.A02.A0A;
        if (c47826Mot == null) {
            return true;
        }
        String str = this.A01;
        LTC ltc = c47826Mot.A00;
        NMB nmb = ltc.A0C;
        nmb.A06(ltc.A04, str, "redirect_url");
        nmb.A06(ltc.A04, "console_error", TraceFieldType.ErrorCode);
        nmb.A06(ltc.A04, StringFormatUtil.formatStrLocaleSafe("Level: %s File: %s, Line %d", consoleMessage.messageLevel().toString(), consoleMessage.sourceId(), Integer.valueOf(consoleMessage.lineNumber())), "error_message");
        nmb.A06(ltc.A04, consoleMessage.message(), "error_stacktrace");
        LTC.A01(ltc, "payflows_custom");
        nmb.A06(ltc.A04, null, "redirect_url");
        nmb.A06(ltc.A04, null, TraceFieldType.ErrorCode);
        nmb.A06(ltc.A04, null, "error_message");
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        N18 n18 = this.A02;
        Stack stack = n18.A0C;
        if (webView != (stack.empty() ? null : stack.peek()) || !z2) {
            return false;
        }
        ((WebView.WebViewTransport) message.obj).setWebView(n18.A01(this.A00, this.A01));
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        FrameLayout frameLayout;
        N18 n18 = this.A02;
        ProgressBar progressBar = n18.A02;
        if (progressBar == null || (frameLayout = n18.A01) == null) {
            return;
        }
        progressBar.setProgress(i);
        progressBar.setVisibility(i == 100 ? 8 : 0);
        PaymentsWebViewParams paymentsWebViewParams = n18.A0B;
        if (paymentsWebViewParams == null || !paymentsWebViewParams.A04.booleanValue()) {
            return;
        }
        frameLayout.setVisibility(i == 100 ? 0 : 8);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        this.A02.A09.A01(this.A00, new C49757Nxl(valueCallback, this));
        return true;
    }

    public void openFileChooser(ValueCallback valueCallback) {
        openFileChooser(valueCallback, "");
    }

    public void openFileChooser(ValueCallback valueCallback, String str, String str2) {
        this.A02.A09.A01(this.A00, new C49756Nxk(valueCallback, this));
    }

    public void openFileChooser(ValueCallback valueCallback, String str) {
        openFileChooser(valueCallback, "", "");
    }
}
