package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import androidx.fragment.app.Fragment;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class NH4 {
    public Context mContext = null;
    public Intent mIntent = null;
    public View mRootView = null;
    public InterfaceC50561OYr mFragmentController = null;
    public InterfaceC50550OYb mWebViewController = null;
    public OZ4 mLiteChromeController = null;

    public static void A08(LVA lva) {
        C0K4 c0k4 = lva.A08;
        if (c0k4 != null) {
            c0k4.getValue();
        } else {
            C24750yX.A0O("checkoutHandler");
            throw C0RU.createAndThrow();
        }
    }

    public void destroy() {
        this.mContext = null;
        this.mIntent = null;
        this.mRootView = null;
        this.mFragmentController = null;
        this.mWebViewController = null;
        this.mLiteChromeController = null;
    }

    public void doUpdateVisitedHistory(LVK lvk, String str, boolean z) {
    }

    public String getUrl() {
        return null;
    }

    public void newWebViewCreated(LVK lvk) {
    }

    public void onActionModeFinished() {
    }

    public void onActionModeStarted() {
    }

    public void onActivityCreated(Bundle bundle) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onAttachFragment(Fragment fragment) {
    }

    public void onBrowserClose() {
    }

    public void onConsoleMessage(ConsoleMessage consoleMessage) {
    }

    public void onDomLoaded(LVK lvk) {
    }

    public void onExtensionCreated(Context context, Intent intent, View view, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb, OZ4 oz4) {
        this.mContext = context;
        this.mIntent = intent;
        this.mRootView = view;
        this.mFragmentController = interfaceC50561OYr;
        this.mWebViewController = interfaceC50550OYb;
        this.mLiteChromeController = oz4;
    }

    public void onFilePickerClose(List list) {
    }

    public void onFirstContentfulPaint(LVK lvk, long j) {
    }

    public void onFullScreenStateEntered(View view) {
    }

    public boolean onHandleBackButtonPress() {
        return false;
    }

    public boolean onHandleInvalidProtocol(String str, int i, boolean z) {
        return false;
    }

    public boolean onHandleNewIntentInBackground(String str, Intent intent) {
        return false;
    }

    public boolean onJsPrompt(String str, String str2, String str3, ORV orv) {
        return false;
    }

    public void onLargestContentfulPaint(LVK lvk, long j) {
    }

    public void onLoadExternalUrl(LVK lvk, String str) {
    }

    public void onLoadResource(LVK lvk, String str) {
    }

    public void onPageFinished(LVK lvk, String str) {
    }

    public void onPageFirstTouch() {
    }

    public void onPageInteractive(LVK lvk, long j) {
    }

    public void onPageStart(String str) {
    }

    public void onPause(boolean z) {
    }

    public void onProgressChanged(int i) {
    }

    public void onReceivedError(LVK lvk, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
    }

    public void onReceivedHttpError(LVK lvk, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
    }

    public void onRequestPermissionResult(boolean z) {
    }

    public void onResume() {
    }

    public void onScrollChanged(int i, int i2, int i3, int i4) {
    }

    public boolean onSetChromeProgressBar() {
        return false;
    }

    public void onSetChromeTitle(String str) {
    }

    public void onSoftKeyboardOrOrientationChanged(boolean z, boolean z2, boolean z3, boolean z4, int i) {
    }

    public void onTouchEvent(View view, MotionEvent motionEvent) {
    }

    public void onTryStartExternalActivityForUntrustedUrl(String str, boolean z, boolean z2) {
    }

    public void onUrlMayChange(String str) {
    }

    public void pushNewWebView(LVK lvk, LVK lvk2) {
    }

    public void restoreWebViewStack(LVK lvk) {
    }

    public void setFragmentController(InterfaceC50561OYr interfaceC50561OYr) {
        this.mFragmentController = interfaceC50561OYr;
    }

    public boolean shouldInterceptLoadUrl(LVK lvk, String str) {
        return false;
    }

    public void shouldInterceptRequestInternal(LVK lvk, WebResourceRequest webResourceRequest) {
    }

    public boolean shouldInterceptShouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
        return false;
    }

    public void shouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
    }

    public void webViewPopped(LVK lvk) {
    }

    public void shouldInterceptRequestInternal(LVK lvk, String str) {
    }
}
