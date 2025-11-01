package com.facebook.quicksilver.webviewprocess;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.M16;

/* loaded from: classes9.dex */
public final class QuicksilverSeparateProcessWebView extends M16 {
    static {
        try {
            WebView.setDataDirectorySuffix("instant_game_webview");
        } catch (IllegalStateException e) {
            C18960nH.A0H("QuicksilverWebViewActivity", "Webview set data directory exception", e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuicksilverSeparateProcessWebView(Context context) {
        super(context, null);
        C24750yX.A0G(context, 1);
        M16.A00(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuicksilverSeparateProcessWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        M16.A00(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuicksilverSeparateProcessWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
        M16.A00(this);
    }
}
