package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.facebook.secure.securewebview.SecureWebView;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.0ri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21470ri extends WebChromeClient {
    public C21480rj A00;

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        return this.A00.A00.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        return this.A00.A00.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public void getVisitedHistory(ValueCallback valueCallback) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0G(valueCallback, 0);
        c21480rj.A00.getVisitedHistory(valueCallback);
    }

    @Override // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0G(webView, 0);
        c21480rj.A00.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return this.A00.A00(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0G(webView, 0);
        C24750yX.A0G(message, 3);
        return c21480rj.A00.onCreateWindow(webView, z, z2, message);
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
        this.A00.A00.onGeolocationPermissionsHidePrompt();
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0I(str, callback);
        c21480rj.A00.onGeolocationPermissionsShowPrompt(str, callback);
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        this.A00.A00.onHideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0I(webView, str);
        C24750yX.A0J(str2, jsResult);
        return c21480rj.A00.onJsAlert(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0I(webView, str);
        C24750yX.A0J(str2, jsResult);
        return c21480rj.A00.onJsBeforeUnload(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        return this.A00.A01(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0I(webView, str);
        C24750yX.A0J(str2, str3);
        C24750yX.A0G(jsPromptResult, 4);
        return c21480rj.A00.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0G(permissionRequest, 0);
        c21480rj.A00.onPermissionRequest(permissionRequest);
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0G(permissionRequest, 0);
        c21480rj.A00.onPermissionRequestCanceled(permissionRequest);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        String str;
        String string;
        if ((webView instanceof SecureWebView) && i >= 20) {
            C21490rk c21490rk = ((SecureWebView) webView).A06;
            if (c21490rk.A02) {
                SecureWebView secureWebView = c21490rk.A03;
                if (secureWebView.getSettings().getJavaScriptEnabled() && (str = c21490rk.A00) != null && !c21490rk.A01) {
                    HashMap map = c21490rk.A04;
                    boolean zContainsKey = map.containsKey(str);
                    String strA0k = c21490rk.A00;
                    if (zContainsKey) {
                        C21620rx c21620rx = (C21620rx) map.get(strA0k);
                        string = c21620rx != null ? c21620rx.A01 : "";
                    } else {
                        C21620rx c21620rx2 = new C21620rx();
                        try {
                            Uri uriA05 = C0C4.A05(strA0k);
                            strA0k = AbstractC10760Rg.A0k(uriA05.getScheme(), "://", uriA05.getAuthority());
                        } catch (Exception unused) {
                        }
                        c21620rx2.A00 = strA0k;
                        string = new BigInteger(130, new SecureRandom()).toString(32);
                        c21620rx2.A01 = string;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        map.put(c21490rk.A00, c21620rx2);
                    }
                    secureWebView.A07(AbstractC10760Rg.A0k("javascript:var __fbAndroidBridgeAuthToken = '", string, "';window.dispatchEvent(new Event('__fbAndroidBridgeAuthTokenInjected'));"));
                    c21490rk.A01 = true;
                }
            }
        }
        C21480rj c21480rj = this.A00;
        C24750yX.A0G(webView, 0);
        c21480rj.A00.onProgressChanged(webView, i);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0I(webView, bitmap);
        c21480rj.A00.onReceivedIcon(webView, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0I(webView, str);
        c21480rj.A00.onReceivedTitle(webView, str);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0I(webView, str);
        c21480rj.A00.onReceivedTouchIconUrl(webView, str, z);
    }

    @Override // android.webkit.WebChromeClient
    public void onRequestFocus(WebView webView) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0G(webView, 0);
        c21480rj.A00.onRequestFocus(webView);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0I(view, customViewCallback);
        c21480rj.A00.onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        C21480rj c21480rj = this.A00;
        C24750yX.A0I(webView, valueCallback);
        C24750yX.A0G(fileChooserParams, 2);
        return c21480rj.A00.onShowFileChooser(webView, valueCallback, fileChooserParams);
    }
}
