package com.facebook.messaging.dma.p041ui;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.secure.securewebview.SecureWebView;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18P;
import p000X.C21370rX;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C45761zk;
import p000X.C48343Mzf;
import p000X.ECE;
import p000X.EnumC34131dQ;
import p000X.EnumC41571rt;
import p000X.M12;
import p000X.M1A;
import p000X.NLN;
import p000X.ViewOnClickListenerC48818NbV;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MsplitContactExportWebviewLauncher extends FbFragmentActivity {
    public ProgressBar A00;
    public NLN A01;
    public MigColorScheme A02;
    public SecureWebView A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public final C273418w A08 = AbstractC165607oQ.A0L();

    /* JADX WARN: Removed duplicated region for block: B:44:0x01ba  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e04f8);
        View viewRequireViewById = requireViewById(R.id._name_removed__res_0x7f0b13fe);
        C24750yX.A0K(viewRequireViewById, "null cannot be cast to non-null type com.facebook.secure.securewebview.SecureWebView");
        this.A03 = (SecureWebView) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id._name_removed__res_0x7f0b0cc8);
        C24750yX.A0K(viewRequireViewById2, AbstractC36434HSp.A00(52));
        this.A00 = (ProgressBar) viewRequireViewById2;
        this.A04 = String.valueOf(getIntent().getStringExtra("initial_url"));
        this.A06 = String.valueOf(getIntent().getStringExtra("terminal_url"));
        String strValueOf = String.valueOf(getIntent().getStringExtra("entrypoint"));
        C273418w.A0C(this.A08).markerStart(479607691);
        C273418w.A0C(this.A08).markerAnnotate(479607691, "entrypoint", strValueOf);
        M1A m1a = new M1A(this);
        ((C21370rX) m1a).A00 = true;
        SecureWebView secureWebView = this.A03;
        String str = "secureWebView";
        if (secureWebView != null) {
            secureWebView.getSettings().setJavaScriptEnabled(true);
            SecureWebView secureWebView2 = this.A03;
            if (secureWebView2 != null) {
                secureWebView2.getSettings().setUseWideViewPort(true);
                SecureWebView secureWebView3 = this.A03;
                if (secureWebView3 != null) {
                    secureWebView3.getSettings().setDomStorageEnabled(true);
                    SecureWebView secureWebView4 = this.A03;
                    if (secureWebView4 != null) {
                        secureWebView4.A06(m1a);
                        SecureWebView secureWebView5 = this.A03;
                        if (secureWebView5 != null) {
                            M12 m12 = new M12();
                            m12.A00 = this;
                            m12.A01 = C273318u.A00(68401);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            secureWebView5.A05(m12);
                            SecureWebView secureWebView6 = this.A03;
                            if (secureWebView6 != null) {
                                secureWebView6.addJavascriptInterface(new C48343Mzf(this, this, secureWebView6), "Android");
                                SecureWebView secureWebView7 = this.A03;
                                if (secureWebView7 != null) {
                                    secureWebView7.A06.A02 = true;
                                    secureWebView7.clearCache(true);
                                    SecureWebView secureWebView8 = this.A03;
                                    if (secureWebView8 != null) {
                                        secureWebView8.clearHistory();
                                        SecureWebView secureWebView9 = this.A03;
                                        if (secureWebView9 != null) {
                                            secureWebView9.clearFormData();
                                            CookieManager.getInstance().removeAllCookies(null);
                                            CookieManager.getInstance().flush();
                                            String str2 = this.A04;
                                            if (str2 != null) {
                                                Uri.Builder builderBuildUpon = AbstractC93734aB.A0F(str2).buildUpon();
                                                C24750yX.A0C(builderBuildUpon);
                                                String str3 = C18P.A0Y().A17;
                                                C24750yX.A0C(str3);
                                                builderBuildUpon.appendQueryParameter("uid", str3);
                                                String strA03 = C24750yX.A03(builderBuildUpon.build());
                                                NLN nln = this.A01;
                                                if (nln == null) {
                                                    str = "secureWebViewHelper";
                                                } else {
                                                    SecureWebView secureWebView10 = this.A03;
                                                    if (secureWebView10 != null) {
                                                        nln.A01(secureWebView10, strA03);
                                                        String str4 = this.A04;
                                                        if (str4 != null) {
                                                            Uri uriA0F = AbstractC93734aB.A0F(str4);
                                                            View viewRequireViewById3 = requireViewById(R.id._name_removed__res_0x7f0b06e9);
                                                            C24750yX.A0K(viewRequireViewById3, C18M.A00(0));
                                                            viewRequireViewById3.setBackgroundColor(EnumC41571rt.A0f.lightModeFallBackColorInt);
                                                            View viewRequireViewById4 = requireViewById(R.id._name_removed__res_0x7f0b06ea);
                                                            C24750yX.A0K(viewRequireViewById4, AbstractC36434HSp.A00(0));
                                                            TextView textView = (TextView) viewRequireViewById4;
                                                            MigColorScheme migColorScheme = this.A02;
                                                            if (migColorScheme != null) {
                                                                AbstractC22355AkG.A16(textView, migColorScheme);
                                                                Uri uri = Uri.parse(uriA0F.toString());
                                                                C24750yX.A0C(uri);
                                                                String host = uri.getHost();
                                                                if (host != null) {
                                                                    if (C24750yX.A0W("www.", 1, host)) {
                                                                        host = AbstractC93734aB.A18(host, 4);
                                                                    }
                                                                    textView.setText(host);
                                                                }
                                                                C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
                                                                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2J;
                                                                MigColorScheme migColorScheme2 = this.A02;
                                                                if (migColorScheme2 != null) {
                                                                    Drawable drawableA0A = c45761zk.A0A(enumC34131dQ, migColorScheme2.B7P());
                                                                    View viewRequireViewById5 = requireViewById(R.id._name_removed__res_0x7f0b0483);
                                                                    C24750yX.A0K(viewRequireViewById5, ECE.A00(0));
                                                                    ImageView imageView = (ImageView) viewRequireViewById5;
                                                                    imageView.setImageDrawable(drawableA0A);
                                                                    ViewOnClickListenerC48818NbV.A01(imageView, this, 78);
                                                                    return;
                                                                }
                                                            }
                                                            str = "migColorScheme";
                                                        } else {
                                                            str = "initialUrl";
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        this.A01 = (NLN) AbstractC272018e.A05(101184);
        this.A02 = AbstractC93754aD.A0Y(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C273418w.A0C(this.A08).markerAnnotate(479607691, "cancel_reason", "web_view_dismissed");
        C273418w.A0C(this.A08).markerEnd(479607691, (short) 4);
        super.onBackPressed();
    }
}
