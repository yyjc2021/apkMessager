package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.security.KeyChain;
import android.security.KeyChainAliasCallback;
import android.text.Html;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.browser.lite.views.BrowserLiteErrorScreen;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01925;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import kotlin.Deprecated;

/* loaded from: classes9.dex */
public final class LJC extends WebViewClient {
    public AbstractC46988MZj A00;

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        C24750yX.A0I(webView, str);
        AbstractC46988MZj abstractC46988MZj = this.A00;
        LVJ lvjA00 = M1G.A00(webView);
        if (abstractC46988MZj instanceof LVI) {
            LVI lvi = (LVI) abstractC46988MZj;
            lvjA00.A0I();
            NBY.A01.A05("doUpdateVisitedHistory %s", str);
            AbstractC48721NNh.A00(lvi.A0A, "BLWVC.doUpdateVisitedHistory");
            Iterator it = lvi.A0J.iterator();
            while (it.hasNext()) {
                ((InterfaceC50582Oay) it.next()).doUpdateVisitedHistory(lvjA00, str, z);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        AbstractC93764aE.A13(webView, message, message2);
        M1G.A00(webView);
        message.sendToTarget();
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        C24750yX.A0I(webView, str);
        AbstractC46988MZj abstractC46988MZj = this.A00;
        M1G.A00(webView);
        if (abstractC46988MZj instanceof LVI) {
            LVI lvi = (LVI) abstractC46988MZj;
            MOO moo = lvi.A0E;
            List list = lvi.A0J;
            if (list != null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                String strA0g = AbstractC44813L6s.A0g("onLoadResource", sbA0k);
                long jA06 = AbstractC44812L6r.A06(strA0g);
                OY0 oy0 = moo.A00;
                AbstractC48721NNh.A03(oy0, sbA0k);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        C24750yX.A0I(webView, str);
        AbstractC46988MZj abstractC46988MZj = this.A00;
        LVJ lvjA00 = M1G.A00(webView);
        if (abstractC46988MZj instanceof LVI) {
            LVI lvi = (LVI) abstractC46988MZj;
            AbstractC48721NNh.A00(lvi.A0A, "BLWVC.onPageCommitVisible");
            if (lvi.A0M) {
                LLK llk = lvi.A05;
                if (llk.A1Q.indexOf(lvjA00) == 0) {
                    C48408N3o c48408N3o = llk.A0f;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (c48408N3o.A0g) {
                        c48408N3o.A0C = jCurrentTimeMillis;
                    }
                }
            }
            if (lvi.A0O) {
                return;
            }
            LLK llk2 = lvi.A05;
            BrowserLiteErrorScreen browserLiteErrorScreen = llk2.A0b;
            if (browserLiteErrorScreen != null) {
                browserLiteErrorScreen.A00();
            }
            BrowserLiteErrorScreen browserLiteErrorScreen2 = llk2.A0c;
            if (browserLiteErrorScreen2 != null) {
                browserLiteErrorScreen2.A00();
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C24750yX.A0I(webView, str);
        AbstractC46988MZj abstractC46988MZj = this.A00;
        LVJ lvjA00 = M1G.A00(webView);
        if (!(abstractC46988MZj instanceof LVI)) {
            MUl mUl = NKV.A02;
            if (mUl == null || mUl.A02 != null) {
                return;
            }
            mUl.A02 = AnonymousClass002.A06();
            return;
        }
        LVI lvi = (LVI) abstractC46988MZj;
        AbstractC48721NNh.A00(lvi.A0A, "BLWVC.onPageFinished");
        Bundle bundle = null;
        lvi.A0I = null;
        OZ4 oz4 = lvi.A0C;
        int iA0O = 0;
        if (oz4 != null) {
            BrowserLiteErrorScreen browserLiteErrorScreen = ((LLK) lvi.A0D).A0b;
            if (browserLiteErrorScreen != null && browserLiteErrorScreen.A01 == C0RG.A00) {
                browserLiteErrorScreen.A00();
            }
            Uri uriA02 = C0C4.A02(LVI.A0S, str);
            oz4.DJd(str, (uriA02 == null || !AnonymousClass001.A1Q(uriA02, "https")) ? C0RG.A0N : C0RG.A01);
        }
        if (lvi.A0M) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (lvjA00.A07 < 0) {
                lvjA00.A0M(jCurrentTimeMillis);
            }
            if (lvjA00.A04 < 0) {
                lvjA00.A0K(jCurrentTimeMillis);
            }
            if (lvjA00.A05 < 0) {
                lvjA00.A0L(jCurrentTimeMillis);
            }
        }
        lvjA00.A0Z = true;
        if (lvi.A0M) {
            lvi.A0M = false;
            NBY.A00(LLK.__redex_internal_original_name, "prefetched: %d, total resources: %d, prefetch rate: %.2f%%", 0, Integer.valueOf(lvi.A00), Float.valueOf((0.0f * 100.0f) / Math.max(1, r5)));
        } else {
            NBY.A01.A05("onPageFinished %s", str);
        }
        lvi.A0A(lvjA00);
        NOT not = lvi.A07;
        LLK llk = lvi.A05;
        if (llk != null) {
            bundle = llk.A0A;
            iA0O = llk.A0O();
        }
        NOT.A01(new LUA(bundle, not, str, iA0O), not);
        if (llk != null) {
            llk.A0u = true;
            if (llk.BKL() == lvjA00 && !lvi.A0O) {
                llk.A0U(lvjA00.A0G());
            }
            NDP ndp = (NDP) llk.A0O.A02.A00;
            if (ndp != null && ndp.A00 != null) {
                List list = ndp.A01;
                if (!list.isEmpty()) {
                    list.get(0);
                }
            }
        }
        MOO moo = lvi.A0E;
        List list2 = lvi.A0J;
        if (list2 != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strA0g = AbstractC44813L6s.A0g("onPageFinished", sbA0k);
            long jA06 = AbstractC44812L6r.A06(strA0g);
            OY0 oy0 = moo.A00;
            AbstractC48721NNh.A03(oy0, sbA0k);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((InterfaceC50582Oay) it.next()).onPageFinished(lvjA00, str);
            }
            AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
        }
        ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs = lvi.A0B;
        if (viewOnTouchListenerC45174LUs != null) {
            viewOnTouchListenerC45174LUs.onPageFinished(lvjA00, str);
        }
        if (llk == null || lvi.A0O) {
            return;
        }
        BrowserLiteErrorScreen browserLiteErrorScreen2 = llk.A0b;
        if (browserLiteErrorScreen2 != null) {
            browserLiteErrorScreen2.A00();
        }
        BrowserLiteErrorScreen browserLiteErrorScreen3 = llk.A0c;
        if (browserLiteErrorScreen3 != null) {
            browserLiteErrorScreen3.A00();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C24750yX.A0I(webView, str);
        this.A00.A09(M1G.A00(webView), str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, final ClientCertRequest clientCertRequest) {
        C24750yX.A0I(webView, clientCertRequest);
        AbstractC46988MZj abstractC46988MZj = this.A00;
        M1G.A00(webView);
        if (abstractC46988MZj instanceof LVI) {
            final LVI lvi = (LVI) abstractC46988MZj;
            if (lvi.A05.A0P() != null) {
                C1BN.A0A();
                if (C18N.A1X(C1CO.A08(), 36310576962404944L)) {
                    KeyChain.choosePrivateKeyAlias(lvi.A05.requireActivity(), new KeyChainAliasCallback() { // from class: X.Naj
                        @Override // android.security.KeyChainAliasCallback
                        public final void alias(String str) {
                            LVI lvi2 = lvi;
                            ClientCertRequest clientCertRequest2 = clientCertRequest;
                            if (str == null) {
                                clientCertRequest2.cancel();
                                return;
                            }
                            Executor executorNewSingleThreadExecutor = lvi2.A0L;
                            if (executorNewSingleThreadExecutor == null) {
                                executorNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC44817L6y(2));
                                lvi2.A0L = executorNewSingleThreadExecutor;
                            }
                            executorNewSingleThreadExecutor.execute(new OD7(clientCertRequest2, lvi2, str));
                        }
                    }, null, null, clientCertRequest.getHost(), clientCertRequest.getPort(), null);
                    return;
                }
            }
        }
        clientCertRequest.cancel();
    }

    @Override // android.webkit.WebViewClient
    @Deprecated(message = "Use onReceivedError with WebResourceRequest instead")
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        AbstractC93764aE.A0j(0, webView, str, str2);
        M1G.A00(webView);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        C24750yX.A0G(webView, 0);
        C18Q.A0W(httpAuthHandler, str, str2);
        AbstractC46988MZj abstractC46988MZj = this.A00;
        M1G.A00(webView);
        C47668MmE c47668MmE = new C47668MmE(httpAuthHandler);
        if (abstractC46988MZj instanceof LVI) {
            AbstractC48721NNh.A00(((LVI) abstractC46988MZj).A0A, "BLWVC.onReceivedHttpAuthRequest");
        }
        c47668MmE.A00.cancel();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        AbstractC93764aE.A13(webView, webResourceRequest, webResourceResponse);
        AbstractC46988MZj abstractC46988MZj = this.A00;
        M1G.A00(webView);
        if ((abstractC46988MZj instanceof LVI) && AbstractC44811L6q.A0V(webResourceRequest).equals(((LVI) abstractC46988MZj).A0H)) {
            webResourceResponse.getStatusCode();
            webResourceResponse.getReasonPhrase();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        C24750yX.A0I(webView, str);
        C24750yX.A0G(str3, 3);
        M1G.A00(webView);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e3, code lost:
    
        if (r1.equals(r9) != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00df A[PHI: r1
      0x00df: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v22 java.lang.String) binds: [B:41:0x00d8, B:44:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c8  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String strA0H;
        C48408N3o c48408N3o;
        OZ4 oz4;
        String host;
        AbstractC93764aE.A13(webView, sslErrorHandler, sslError);
        AbstractC46988MZj abstractC46988MZj = this.A00;
        LVJ lvjA00 = M1G.A00(webView);
        C47667MmD c47667MmD = new C47667MmD(sslErrorHandler);
        if (abstractC46988MZj instanceof LVI) {
            LVI lvi = (LVI) abstractC46988MZj;
            NBY.A01.A05("onReceivedSslError %s", sslError.toString());
            AbstractC48721NNh.A00(lvi.A0A, "BLWVC.onReceivedSslError");
            LLK llk = lvi.A05;
            if (llk.BKL() == lvjA00) {
                String url = sslError.getUrl();
                if (lvi.A0Q) {
                    if (!lvi.A0M || !lvi.A05.A09.toString().equals(url)) {
                        strA0H = lvi.A0I;
                        if (strA0H != null) {
                        }
                    }
                    if ((llk.A09.toString().equals(sslError.getUrl()) || (lvjA00 != null && !lvjA00.A0b)) && lvi.A04 == null) {
                        lvi.A04 = sslError;
                        c48408N3o = llk.A0f;
                        int primaryError = sslError.getPrimaryError();
                        if (c48408N3o.A0g) {
                            c48408N3o.A03 = primaryError;
                        }
                    }
                    oz4 = lvi.A0C;
                    if (oz4 != null) {
                        oz4.CRI(sslError.getUrl());
                    }
                    if (lvi.A03.getBooleanExtra("BrowserLiteIntent.EXTRA_NEW_SSL_ERROR_SCREEN_ENABLED", false)) {
                        LLB llb = new LLB();
                        llb.A00 = llk;
                        C0X0 c0x0 = llk.mFragmentManager;
                        if (c0x0 != null) {
                            C0A7 c0a7A0F = ECF.A0F(c0x0);
                            c0a7A0F.A0R(llb, "SSLDialog");
                            c0a7A0F.A07();
                            return;
                        }
                        return;
                    }
                    LLK llk2 = (LLK) lvi.A0D;
                    BrowserLiteErrorScreen browserLiteErrorScreen = llk2.A0b;
                    if (browserLiteErrorScreen == null) {
                        View view = llk2.mView;
                        browserLiteErrorScreen = null;
                        if (view != null) {
                            ViewStub viewStub = (ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b0303);
                            if (viewStub != null) {
                                browserLiteErrorScreen = (BrowserLiteErrorScreen) AbstractC44811L6q.A04(viewStub, C01932._name_removed__res_0x7f1e00d0);
                            } else {
                                c47667MmD.A00.cancel();
                            }
                        }
                    }
                    llk2.A0b = browserLiteErrorScreen;
                    if (browserLiteErrorScreen != null) {
                        OZ4 oz42 = llk2.A0X;
                        browserLiteErrorScreen.A01 = C0RG.A00;
                        String url2 = sslError.getUrl();
                        Pattern pattern = AbstractC48728NNx.A01;
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(url2);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        String strEscapeHtml = null;
                        if (uriA04 != null && (host = uriA04.getHost()) != null) {
                            strEscapeHtml = Html.escapeHtml(host);
                        }
                        Context context = browserLiteErrorScreen.A00;
                        String strA0f = C18O.A0f(context, strEscapeHtml, R.string._name_removed__res_0x7f140192);
                        ViewOnClickListenerC48800NbD viewOnClickListenerC48800NbD = new ViewOnClickListenerC48800NbD(llk2, llk2, browserLiteErrorScreen, lvjA00, c47667MmD);
                        ViewOnClickListenerC48817NbU viewOnClickListenerC48817NbU = new ViewOnClickListenerC48817NbU(7, oz42, browserLiteErrorScreen, c47667MmD);
                        int primaryError2 = sslError.getPrimaryError();
                        String str = primaryError2 != 0 ? primaryError2 != 1 ? primaryError2 != 2 ? primaryError2 != 3 ? primaryError2 != 4 ? primaryError2 != 5 ? null : "SSL_INVALID" : "SSL_DATE_INVALID" : "SSL_UNTRUSTED" : "SSL_IDMISMATCH" : "SSL_EXPIRED" : "SSL_NOTYETVALID";
                        Integer num = browserLiteErrorScreen.A01;
                        if (num == C0RG.A0N || num == C0RG.A0C) {
                            return;
                        }
                        ImageView imageViewA0Q = AbstractC36436HSr.A0Q(browserLiteErrorScreen, R.id._name_removed__res_0x7f0b02fe);
                        imageViewA0Q.setImageResource(C01892.fb_ic_caution_triangle_filled_24);
                        imageViewA0Q.setColorFilter(C41601rw.A02.A01(context));
                        TextView textViewA0B = AbstractC165607oQ.A0B(browserLiteErrorScreen, R.id._name_removed__res_0x7f0b02ff);
                        textViewA0B.setText(R.string._name_removed__res_0x7f140193);
                        textViewA0B.setTextAppearance(C01942._name_removed__res_0x7f1f0438);
                        TextView textViewA0B2 = AbstractC165607oQ.A0B(browserLiteErrorScreen, R.id._name_removed__res_0x7f0b02fb);
                        textViewA0B2.setText(strA0f);
                        textViewA0B2.setTextAppearance(C01942._name_removed__res_0x7f1f03ee);
                        TextView textViewA0B3 = AbstractC165607oQ.A0B(browserLiteErrorScreen, R.id._name_removed__res_0x7f0b02fd);
                        if (!AbstractC29281Ij.A0A(str)) {
                            textViewA0B3.setText(str);
                            textViewA0B3.setTextAppearance(C01942._name_removed__res_0x7f1f03ee);
                        }
                        TextView textViewA0B4 = AbstractC165607oQ.A0B(browserLiteErrorScreen, R.id._name_removed__res_0x7f0b02fa);
                        textViewA0B4.setTextAppearance(C01942._name_removed__res_0x7f1f03f9);
                        textViewA0B4.setText(R.string._name_removed__res_0x7f140191);
                        textViewA0B4.setOnClickListener(viewOnClickListenerC48800NbD);
                        TextView textViewA0B5 = AbstractC165607oQ.A0B(browserLiteErrorScreen, R.id._name_removed__res_0x7f0b02fc);
                        textViewA0B5.setTextAppearance(C01942._name_removed__res_0x7f1f03fd);
                        textViewA0B5.setText(R.string._name_removed__res_0x7f140190);
                        textViewA0B5.setOnClickListener(viewOnClickListenerC48817NbU);
                        browserLiteErrorScreen.A04 = true;
                        browserLiteErrorScreen.A03 = true;
                        browserLiteErrorScreen.setVisibility(0);
                        return;
                    }
                    return;
                }
                strA0H = lvjA00.A0H();
                if (strA0H != null && !"about:blank".equals(strA0H)) {
                }
                if (llk.A09.toString().equals(sslError.getUrl())) {
                    lvi.A04 = sslError;
                    c48408N3o = llk.A0f;
                    int primaryError3 = sslError.getPrimaryError();
                    if (c48408N3o.A0g) {
                    }
                } else {
                    lvi.A04 = sslError;
                    c48408N3o = llk.A0f;
                    int primaryError32 = sslError.getPrimaryError();
                    if (c48408N3o.A0g) {
                    }
                }
                oz4 = lvi.A0C;
                if (oz4 != null) {
                }
                if (lvi.A03.getBooleanExtra("BrowserLiteIntent.EXTRA_NEW_SSL_ERROR_SCREEN_ENABLED", false)) {
                }
            }
        }
        c47667MmD.A00.cancel();
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        ViewStub viewStub;
        C24750yX.A0I(webView, renderProcessGoneDetail);
        AbstractC46988MZj abstractC46988MZj = this.A00;
        LVJ lvjA00 = M1G.A00(webView);
        if (abstractC46988MZj instanceof LVH) {
            NKV.A01();
            return true;
        }
        LVI lvi = (LVI) abstractC46988MZj;
        OY0 oy0 = lvi.A0A;
        AbstractC48721NNh.A00(oy0, "BLWVC.onRenderProcessGone");
        LLK llk = lvi.A05;
        if (llk == null) {
            return false;
        }
        MJR mjr = MJR.A2A;
        Integer num = C0RG.A0C;
        String str = renderProcessGoneDetail.didCrash() ? "crash" : "kill";
        OZQ ozq = llk.A0S;
        if (ozq != null) {
            ozq.Ber(llk.A0f.A02(mjr, num, str));
        }
        LLK llk2 = (LLK) lvi.A0D;
        if (llk2.A0P() != null) {
            llk2.A0P();
            llk2.A0P();
        }
        if (!lvi.A03.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_SHOW_RENDERER_CRASH_RECOVERY_SCREEN", false)) {
            llk.AGL(null);
            return true;
        }
        AbstractC48721NNh.A00(oy0, "BLWVC.onRenderProcessGone.showMessage");
        BrowserLiteErrorScreen browserLiteErrorScreen = llk.A0c;
        BrowserLiteErrorScreen browserLiteErrorScreen2 = null;
        if (browserLiteErrorScreen != null) {
            browserLiteErrorScreen2 = browserLiteErrorScreen;
        } else {
            View view = llk.mView;
            if (view != null && (viewStub = (ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b0308)) != null) {
                browserLiteErrorScreen = (BrowserLiteErrorScreen) AbstractC44811L6q.A04(viewStub, C01932._name_removed__res_0x7f1e00db);
                browserLiteErrorScreen2 = browserLiteErrorScreen;
            }
        }
        llk.A0c = browserLiteErrorScreen2;
        if (browserLiteErrorScreen2 == null) {
            return true;
        }
        if (llk.A0I == null) {
            MTL mtl = new MTL();
            mtl.A01 = 0;
            mtl.A00 = 0;
            mtl.A02 = new Handler();
            mtl.A03 = new OAG(mtl, lvjA00);
            llk.A0I = mtl;
        }
        ViewOnClickListenerC48816NbT viewOnClickListenerC48816NbT = new ViewOnClickListenerC48816NbT(llk, lvjA00, 3);
        browserLiteErrorScreen2.A01 = num;
        Context context = browserLiteErrorScreen2.A00;
        String string = context.getString(R.string._name_removed__res_0x7f14012b);
        AbstractC44812L6r.A1F(context);
        ViewOnClickListenerC48816NbT viewOnClickListenerC48816NbT2 = new ViewOnClickListenerC48816NbT(browserLiteErrorScreen2, viewOnClickListenerC48816NbT, 12);
        if (browserLiteErrorScreen2.A01 != num) {
            return true;
        }
        C41601rw c41601rw = new C41601rw(context, null);
        browserLiteErrorScreen2.requireViewById(R.id._name_removed__res_0x7f0b030d).setBackgroundColor(new C41601rw(context, null).A00(EnumC41571rt.A29));
        ImageView imageViewA0Q = AbstractC36436HSr.A0Q(browserLiteErrorScreen2, R.id._name_removed__res_0x7f0b0310);
        imageViewA0Q.setImageResource(C01925.error_page_illustrations_fds_failedloadingstate_generalerror);
        imageViewA0Q.setColorFilter(C41601rw.A02.A01(context));
        TextView textViewA0B = AbstractC165607oQ.A0B(browserLiteErrorScreen2, R.id._name_removed__res_0x7f0b0312);
        textViewA0B.setText(R.string._name_removed__res_0x7f14012c);
        Pattern pattern = AbstractC48728NNx.A01;
        textViewA0B.setTextAppearance(C01942._name_removed__res_0x7f1f0436);
        TextView textViewA0B2 = AbstractC165607oQ.A0B(browserLiteErrorScreen2, R.id._name_removed__res_0x7f0b030e);
        textViewA0B2.setText(string);
        textViewA0B2.setTextAppearance(C01942._name_removed__res_0x7f1f0406);
        browserLiteErrorScreen2.requireViewById(R.id._name_removed__res_0x7f0b030f);
        TextView textViewA0B3 = AbstractC165607oQ.A0B(browserLiteErrorScreen2, R.id._name_removed__res_0x7f0b0311);
        textViewA0B3.setTextAppearance(C01942._name_removed__res_0x7f1f03f9);
        textViewA0B3.setText(R.string._name_removed__res_0x7f14012a);
        textViewA0B3.setBackgroundTintList(AbstractC36438HSt.A0O(new int[][]{new int[]{android.R.attr.state_pressed}, new int[0]}, c41601rw.A00(EnumC41571rt.A1N), c41601rw.A00(EnumC41571rt.A1H)));
        textViewA0B3.setTextColor(c41601rw.A00(EnumC41571rt.A1O));
        textViewA0B3.setOnClickListener(viewOnClickListenerC48816NbT2);
        browserLiteErrorScreen2.A04 = true;
        browserLiteErrorScreen2.A03 = true;
        browserLiteErrorScreen2.setVisibility(0);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        C24750yX.A0G(webView, 0);
        M1G.A00(webView);
    }

    @Override // android.webkit.WebViewClient
    @Deprecated(message = "Use shouldInterceptRequest with WebResourceRequest instead")
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        C24750yX.A0I(webView, str);
        AbstractC46988MZj abstractC46988MZj = this.A00;
        LVJ lvjA00 = M1G.A00(webView);
        if (!(abstractC46988MZj instanceof LVI)) {
            return null;
        }
        LVI lvi = (LVI) abstractC46988MZj;
        WebResourceResponse webResourceResponseA00 = LVI.A00(C0C4.A04(str), lvi, "");
        return webResourceResponseA00 == null ? LVI.A01(null, lvi, lvjA00, str) : webResourceResponseA00;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        boolean zA0U = C24750yX.A0U(webView, keyEvent);
        M1G.A00(webView);
        return zA0U;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Object[] objArr;
        String str;
        String host;
        C24750yX.A0I(webView, webResourceRequest);
        AbstractC46988MZj abstractC46988MZj = this.A00;
        LVJ lvjA00 = M1G.A00(webView);
        if (!(abstractC46988MZj instanceof LVI)) {
            C24750yX.A0G(lvjA00, 0);
            return abstractC46988MZj.A05(lvjA00, C24750yX.A03(webResourceRequest.getUrl()));
        }
        LVI lvi = (LVI) abstractC46988MZj;
        String strA0V = AbstractC44811L6q.A0V(webResourceRequest);
        boolean z = false;
        NBY.A00(LLK.__redex_internal_original_name, "shouldOverrideUrlLoading %s", strA0V);
        if (lvjA00.A0H() != null) {
            String strA0H = lvjA00.A0H();
            Set set = NQ1.A05;
            C24750yX.A0G(strA0H, 0);
            Uri uriA01 = NQ1.A01(strA0H);
            if (uriA01 != null && (host = uriA01.getHost()) != null) {
                String strA0u = AbstractC93754aD.A0u(Locale.US, host);
                if (AbstractC44810L6p.A1a(".facebook.com", strA0u) || AbstractC44810L6p.A1a(".instagram.com", strA0u)) {
                    z = true;
                }
            }
        }
        if (!webResourceRequest.isForMainFrame() && !webResourceRequest.hasGesture() && !z && "intent".equalsIgnoreCase(webResourceRequest.getUrl().getScheme())) {
            objArr = new Object[]{strA0V};
            str = "Blocking intent navigation with no user gesture for %s";
        } else {
            if (webResourceRequest.hasGesture() || webResourceRequest.isRedirect() || !lvjA00.A0b || !lvi.A0P || z) {
                boolean zA04 = LVI.A04(lvi, lvjA00, Boolean.valueOf(webResourceRequest.isForMainFrame()), Boolean.valueOf(webResourceRequest.isRedirect()), strA0V);
                if (!zA04) {
                    lvi.A0I = strA0V;
                    if (lvi.A0H == null) {
                        lvi.A0H = strA0V;
                    }
                }
                Uri uriA012 = C0C4.A01(LVI.A0S, strA0V);
                lvi.A0P = (!zA04 || uriA012 == null || NQ1.A04(uriA012)) ? false : true;
                return zA04;
            }
            objArr = new Object[]{strA0V};
            str = "Blocking url change with no user gesture and no redirect for %s";
        }
        NBY.A00(LLK.__redex_internal_original_name, str, objArr);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        AbstractC93764aE.A13(webView, webResourceRequest, webResourceError);
        this.A00.A08(M1G.A00(webView), webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        C24750yX.A0I(webView, webResourceRequest);
        return this.A00.A06(webResourceRequest, M1G.A00(webView));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C24750yX.A0I(webView, str);
        return this.A00.A05(M1G.A00(webView), str);
    }
}
