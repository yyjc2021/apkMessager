package p000X;

import android.content.Context;
import android.webkit.WebView;
import androidx.webkit.WebViewCompat;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NGH {
    public static final Set A01 = AbstractC23750vr.A07("metadisclaimerfooter.eligibledomains", "metadisclaimerfooter.targetids", "pollingduration.get");
    public WebView A00;

    public static final void A00(OTB otb, NGH ngh) {
        try {
            WebView webView = ngh.A00;
            if (webView != null) {
                WebViewCompat.A00(webView, otb.Cu7(), ngh instanceof C45173LUq ? ((C45173LUq) ngh).A03 : ((C45172LUp) ngh).A01);
            }
        } catch (Exception e) {
            C18960nH.A0H("MfaBaseJsBridge", "JS injection failed", e);
        }
    }

    private void A02(WebView webView, OTB otb) {
        if (this instanceof C45173LUq) {
            webView.evaluateJavascript(otb.Cu7(), null);
        } else {
            ((C45172LUp) this).A00.A0B.A00(null, otb, C0RG.A00, C0RG.A01);
        }
    }

    public final void A01() {
        try {
            WebView webView = this.A00;
            if (webView != null) {
                WebViewCompat.A05(webView, new C48914NdG(this), "MfaJsBridge", this instanceof C45173LUq ? ((C45173LUq) this).A03 : ((C45172LUp) this).A01);
            }
        } catch (Exception e) {
            C18960nH.A0H("MfaBaseJsBridge", "JS injection failed", e);
        }
    }

    public void A03(boolean z, boolean z2) {
        WebView webView = this.A00;
        if (webView != null) {
            if (z) {
                Context contextA0B = AbstractC93734aB.A0B(webView);
                C49057Nfn c49057Nfn = new C49057Nfn();
                c49057Nfn.A00 = contextA0B;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A02(webView, c49057Nfn);
            }
            Context contextA0B2 = AbstractC93734aB.A0B(webView);
            C49058Nfo c49058Nfo = new C49058Nfo();
            c49058Nfo.A00 = contextA0B2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A02(webView, c49058Nfo);
            if (z2) {
                C49059Nfp c49059Nfp = new C49059Nfp();
                c49059Nfp.A00 = contextA0B2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A02(webView, c49059Nfp);
            }
        }
    }
}
