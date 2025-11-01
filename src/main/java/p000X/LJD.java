package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LJD extends WebViewClient {
    public final WebView A00;
    public final C266916e A01;
    public final /* synthetic */ N18 A02;

    public LJD(WebView webView, N18 n18) {
        this.A02 = n18;
        this.A00 = webView;
        ArrayList arrayListA0u = AnonymousClass001.A0u(4);
        C49818Nzv c49818Nzv = new C49818Nzv(webView, this);
        C17H c17h = new C17H();
        c17h.A00 = c49818Nzv;
        c17h.A01 = new InterfaceC268816x[0];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0u.add(c17h);
        AbstractC18500mL abstractC18500mL = AbstractC13030bB.A00;
        Integer num = C0RG.A01;
        AnonymousClass176 anonymousClass176 = new AnonymousClass176();
        anonymousClass176.A00 = abstractC18500mL;
        anonymousClass176.A01 = num;
        anonymousClass176.A02 = new InterfaceC268816x[0];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0u.add(anonymousClass176);
        AnonymousClass154 anonymousClass154 = new AnonymousClass154();
        InterfaceC20890qj[] interfaceC20890qjArr = (InterfaceC20890qj[]) arrayListA0u.toArray(new InterfaceC20890qj[arrayListA0u.size()]);
        C266916e c266916e = new C266916e();
        c266916e.A01 = interfaceC20890qjArr;
        c266916e.A00 = anonymousClass154;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c266916e;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C47826Mot c47826Mot = this.A02.A0A;
        if (c47826Mot != null) {
            LTC ltc = c47826Mot.A00;
            if (LTC.A02(ltc, ltc.A07.A04, str)) {
                webView.loadUrl("javascript:ReadHtml.processHTML(document.getElementById('pares').innerText);");
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C47826Mot c47826Mot = this.A02.A0A;
        if (c47826Mot != null) {
            LTC ltc = c47826Mot.A00;
            ltc.A0C.A06(ltc.A04, str, "redirect_url");
            LTC.A01(ltc, "payflows_redirect");
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        C47826Mot c47826Mot = this.A02.A0A;
        if (c47826Mot != null) {
            int statusCode = webResourceResponse.getStatusCode();
            String reasonPhrase = webResourceResponse.getReasonPhrase();
            String strA0V = AbstractC44811L6q.A0V(webResourceRequest);
            LTC ltc = c47826Mot.A00;
            NMB nmb = ltc.A0C;
            nmb.A06(ltc.A04, strA0V, "redirect_url");
            nmb.A06(ltc.A04, Integer.valueOf(statusCode), TraceFieldType.ErrorCode);
            nmb.A06(ltc.A04, reasonPhrase, "error_message");
            LTC.A01(ltc, "payflows_custom");
            nmb.A06(ltc.A04, null, "redirect_url");
            nmb.A06(ltc.A04, null, TraceFieldType.ErrorCode);
            nmb.A06(ltc.A04, null, "error_message");
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (webView != this.A00) {
            C0NH c0nhA0I = C18N.A0I(this.A02.A08);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(webView, "Servicing different webview: ", sbA0k);
            c0nhA0I.DBI("PaymentsWebViewHelper", sbA0k.toString());
        }
        C266916e c266916e = this.A01;
        Context context = this.A02.A00;
        Uri uri = Uri.parse(str);
        C17B c17b = new C17B();
        c17b.A00 = context;
        c17b.A01 = uri;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        for (InterfaceC20890qj interfaceC20890qj : c266916e.A01) {
            int iIntValue = interfaceC20890qj.Cj4(c17b).intValue();
            if (iIntValue == 1) {
                return false;
            }
            if (iIntValue == 2) {
                return true;
            }
        }
        AnonymousClass119 anonymousClass119 = c266916e.A00;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Uri not handled: ");
        anonymousClass119.CqP("LinkHandler", AnonymousClass001.A0b(c17b.A01, sbA0k2), null);
        return true;
    }
}
