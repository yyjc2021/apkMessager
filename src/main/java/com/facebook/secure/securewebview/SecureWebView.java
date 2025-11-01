package com.facebook.secure.securewebview;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC13030bB;
import p000X.AbstractC18500mL;
import p000X.AnonymousClass001;
import p000X.AnonymousClass119;
import p000X.AnonymousClass154;
import p000X.C0C4;
import p000X.C18960nH;
import p000X.C21180rE;
import p000X.C21210rH;
import p000X.C21360rW;
import p000X.C21370rX;
import p000X.C21470ri;
import p000X.C21480rj;
import p000X.C21490rk;
import p000X.C21620rx;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public class SecureWebView extends WebView {
    public AnonymousClass119 A00;
    public C21180rE A01;
    public String A02;
    public ArrayList A03;
    public boolean A04;
    public boolean A05;
    public final C21490rk A06;
    public final Context A07;

    public static void A01(WebSettings webSettings) {
        webSettings.setMixedContentMode(1);
    }

    public static void A02(WebSettings webSettings) {
        webSettings.setAllowFileAccessFromFileURLs(false);
        webSettings.setAllowUniversalAccessFromFileURLs(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0003, code lost:
    
        r4 = getUrl();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A08(String str) {
        String url;
        C21620rx c21620rx;
        if (str == null || url == null) {
            return false;
        }
        C21490rk c21490rk = this.A06;
        if (!c21490rk.A02) {
            return true;
        }
        try {
            Uri uriA05 = C0C4.A05(url);
            url = AbstractC10760Rg.A0k(uriA05.getScheme(), "://", uriA05.getAuthority());
        } catch (Exception unused) {
        }
        HashMap map = c21490rk.A04;
        if (!map.containsKey(url) || (c21620rx = (C21620rx) map.get(url)) == null) {
            return false;
        }
        return str.equals(c21620rx.A01);
    }

    public static final void A03(SecureWebView secureWebView, AbstractC18500mL abstractC18500mL, String str, Collection collection) {
        if (collection != null) {
            try {
                if (!abstractC18500mL.A01(C0C4.A04(str))) {
                    C18960nH.A0N(secureWebView.A02, "SecureUriWebView cannot load the cookie for the url \n%s\n. Please verify your cookie settings.\n", str);
                    return;
                }
                try {
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.flush();
                    cookieManager.setAcceptCookie(true);
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        cookieManager.setCookie(str, AnonymousClass001.A0h(it));
                    }
                } catch (IllegalArgumentException unused) {
                }
            } catch (SecurityException e) {
                C18960nH.A0K(secureWebView.A02, "Parse url run triggers the exception on url: \n%s\n", e, str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A04(SecureWebView secureWebView, AbstractC18500mL abstractC18500mL, String str, Collection collection, Map map) {
        if (secureWebView.A01.A00(secureWebView.getContext(), str).intValue() == 0) {
            if (map == null) {
                map = AnonymousClass001.A0w();
            }
            Iterator it = secureWebView.A03.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("execute");
            }
            A03(secureWebView, abstractC18500mL, str, collection);
            super.loadUrl(str, map);
        }
    }

    public final void A05(C21480rj c21480rj) {
        AnonymousClass119 anonymousClass119;
        if (this.A04 && (anonymousClass119 = this.A00) != null) {
            anonymousClass119.CqP("webview.SecureWebView", "WebChromeClient has been set already", null);
        }
        this.A04 = true;
        C21470ri c21470ri = new C21470ri();
        c21470ri.A00 = c21480rj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        super.setWebChromeClient(c21470ri);
    }

    public final void A06(C21370rX c21370rX) {
        AnonymousClass119 anonymousClass119;
        if (this.A05 && (anonymousClass119 = this.A00) != null) {
            anonymousClass119.CqP("webview.SecureWebView", "WebViewClient has been set already", null);
        }
        this.A05 = true;
        C21360rW c21360rW = new C21360rW();
        c21360rW.A00 = c21370rX;
        c21360rW.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        super.setWebViewClient(c21360rW);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map map) {
        if (map != null) {
            A04(this, AbstractC13030bB.A00, str, null, map);
        } else {
            A04(this, AbstractC13030bB.A00, str, null, AnonymousClass001.A0w());
        }
    }

    public SecureWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A06 = new C21490rk(this);
        this.A07 = C21210rH.A00(context, this);
        A00();
    }

    private void A00() {
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        A02(settings);
        A01(settings);
        AnonymousClass154 anonymousClass154 = new AnonymousClass154();
        this.A03 = AnonymousClass001.A0t();
        this.A00 = anonymousClass154;
        this.A05 = false;
        this.A04 = false;
    }

    public void A07(String str) {
        super.loadUrl(str);
    }

    public SecureWebView(Context context) {
        super(context);
        this.A06 = new C21490rk(this);
        this.A07 = C21210rH.A00(context, this);
        A00();
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        loadUrl(str, null);
    }

    public SecureWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A06 = new C21490rk(this);
        this.A07 = C21210rH.A00(context, this);
        A00();
    }

    public SecureWebView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.A06 = new C21490rk(this);
        this.A07 = C21210rH.A00(context, this);
        A00();
    }

    @Deprecated
    public SecureWebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i, z);
        this.A06 = new C21490rk(this);
        this.A07 = C21210rH.A00(context, this);
        A00();
    }
}
