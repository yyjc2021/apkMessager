package p000X;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.about.MessengerAboutLicenseActivity;
import com.facebook.webview.BasicWebViewDoNotUse;
import com.facebook.widget.listview.EmptyListViewItem;

/* loaded from: classes9.dex */
public final class M19 extends C21370rX {

    /* renamed from: $t */
    public final int f2784$t;
    public final Object A00;

    public M19(Object obj, int i) {
        this.f2784$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C21370rX
    public void A01(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (2 - this.f2784$t != 0) {
            super.A01(webView, sslErrorHandler, sslError);
            return;
        }
        AbstractC93764aE.A13(webView, sslErrorHandler, sslError);
        C18960nH.A0G("QuicksilverWebViewActivity", sslError.toString());
        super.A01(webView, sslErrorHandler, sslError);
    }

    @Override // p000X.C21370rX
    public void A02(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (2 - this.f2784$t != 0) {
            super.A02(webView, webResourceRequest, webResourceResponse);
            return;
        }
        AbstractC93764aE.A13(webView, webResourceRequest, webResourceResponse);
        C18960nH.A0G("QuicksilverWebViewActivity", webResourceResponse.toString());
        super.A02(webView, webResourceRequest, webResourceResponse);
    }

    @Override // p000X.C21370rX
    public void A03(WebView webView, int i, String str, String str2) {
        switch (this.f2784$t) {
            case 1:
                AbstractC93764aE.A0j(0, webView, str, str2);
                super.A03(webView, i, str, str2);
                ((MessengerAboutLicenseActivity) this.A00).A03 = true;
                break;
            case 2:
                AbstractC93764aE.A0j(0, webView, str, str2);
                C18960nH.A0G("QuicksilverWebViewActivity", AbstractC10760Rg.A0D(i, str));
                super.A03(webView, i, str, str2);
                break;
            default:
                super.A03(webView, i, str, str2);
                break;
        }
    }

    @Override // p000X.C21370rX
    public void A04(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (2 - this.f2784$t != 0) {
            super.A04(webView, webResourceRequest, webResourceError);
            return;
        }
        AbstractC93764aE.A13(webView, webResourceRequest, webResourceError);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(webResourceError.getErrorCode());
        C18960nH.A0G("QuicksilverWebViewActivity", AnonymousClass001.A0b(webResourceError.getDescription(), sbA0k));
        super.A04(webView, webResourceRequest, webResourceError);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0038, code lost:
    
        if (r0 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0044, code lost:
    
        if (r0 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x004a, code lost:
    
        r0.setVisibility(r5 ? 1 : 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x004d, code lost:
    
        return;
     */
    @Override // p000X.C21370rX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(WebView webView, String str) {
        String str2;
        View view;
        switch (this.f2784$t) {
            case 0:
                C24750yX.A0I(webView, str);
                super.A05(webView, str);
                ((View) this.A00).setVisibility(8);
                return;
            case 1:
                boolean zA0U = C24750yX.A0U(webView, str);
                super.A05(webView, str);
                MessengerAboutLicenseActivity messengerAboutLicenseActivity = (MessengerAboutLicenseActivity) this.A00;
                EmptyListViewItem emptyListViewItem = messengerAboutLicenseActivity.A02;
                if (emptyListViewItem != null) {
                    emptyListViewItem.setVisibility(8);
                    str2 = "connectionErrorContainer";
                    if (!messengerAboutLicenseActivity.A03) {
                        ViewGroup viewGroup = messengerAboutLicenseActivity.A00;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(8);
                            view = messengerAboutLicenseActivity.A01;
                            break;
                        }
                    } else {
                        BasicWebViewDoNotUse basicWebViewDoNotUse = messengerAboutLicenseActivity.A01;
                        if (basicWebViewDoNotUse != null) {
                            basicWebViewDoNotUse.setVisibility(8);
                            view = messengerAboutLicenseActivity.A00;
                            break;
                        }
                        C24750yX.A0O("basicWebView");
                    }
                    throw C0RU.createAndThrow();
                }
                str2 = "emptyItemView";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            default:
                super.A05(webView, str);
                return;
        }
    }

    @Override // p000X.C21370rX
    public void A06(WebView webView, String str, Bitmap bitmap) {
        if (this.f2784$t != 0) {
            super.A06(webView, str, bitmap);
        } else {
            super.A06(webView, str, bitmap);
            ((View) this.A00).setVisibility(0);
        }
    }

    @Override // p000X.C21370rX
    public boolean A07(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (2 - this.f2784$t != 0) {
            return super.A07(webView, renderProcessGoneDetail);
        }
        C24750yX.A0G(renderProcessGoneDetail, 1);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("onRenderProcessGone priority: ");
        sbA0k.append(renderProcessGoneDetail.rendererPriorityAtExit());
        sbA0k.append(", didCrash: ");
        sbA0k.append(renderProcessGoneDetail.didCrash());
        String string = sbA0k.toString();
        C18960nH.A0G("QuicksilverWebViewActivity", string);
        C176248Ks c176248Ks = ((M16) this.A00).A01;
        if (c176248Ks == null) {
            return true;
        }
        if (C18N.A1X(C1CO.A0A(string), 36318883405445828L)) {
            c176248Ks.A0P = true;
            C176248Ks.A03(c176248Ks);
            return true;
        }
        if (c176248Ks.A0V().isPresent() && c176248Ks.A0V().get() != null) {
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(AbstractC93734aB.A0B((View) ((InterfaceC30182EBy) c176248Ks.A0V().get())));
            C41693Jlu c41693JluA00 = AbstractC40386JCd.A00(c41681s6A0L);
            I10 i10A00 = AbstractC40385JCc.A00(c41681s6A0L);
            i10A00.A04.A02 = c41681s6A0L.A0P(2132032126);
            c41693JluA00.A00 = i10A00;
            c41693JluA00.A01(CallerContext.A0B(AbstractC165597oP.A00(129))).A01();
        }
        c176248Ks.A0c(string);
        return true;
    }
}
