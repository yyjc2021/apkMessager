package p000X;

import android.graphics.Bitmap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.browser.lite.extensions.mfa.base.MfaRequestHandler;
import com.meta.mfa.blokswebview.impl.BloksWebViewMfaController;
import com.meta.mfa.platform.MfaPlatformCredentialManager;
import java.util.HashMap;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M1C extends C21370rX implements InterfaceC21420rc {
    public C48128MuG A00;

    @Override // p000X.C21370rX
    public void A04(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.A04(webView, webResourceRequest, webResourceError);
        C48128MuG c48128MuG = this.A00;
        if (c48128MuG != null) {
            int errorCode = webResourceError.getErrorCode();
            String string = webResourceError.getDescription().toString();
            String strA0V = AbstractC44811L6q.A0V(webResourceRequest);
            HTZ htz = c48128MuG.A04;
            InterfaceC44543KyP interfaceC44543KyPA0B = htz.A0B();
            if (interfaceC44543KyPA0B != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("domain", strA0V);
                AnonymousClass001.A1E("code", mapA0w, errorCode);
                mapA0w.put("description", string);
                AbstractC36766Hcw.A01(htz, c48128MuG.A03, AbstractC44812L6r.A0x(mapA0w), interfaceC44543KyPA0B);
            }
        }
    }

    @Override // p000X.C21370rX
    public void A05(WebView webView, String str) {
        super.A05(webView, str);
        C48128MuG c48128MuG = this.A00;
        if (c48128MuG != null) {
            HTZ htz = c48128MuG.A04;
            String strA11 = AbstractC22357AkI.A11(htz, "", 38);
            String strA112 = AbstractC22357AkI.A11(htz, "", 41);
            String strA113 = AbstractC22357AkI.A11(htz, "", 42);
            String string = htz.getString(55);
            if ("POST".equals(strA113) && !"".equals(strA112) && str.contains("<html> <head>  <script> function post(input) { var sourceURI = input['inlineUrl'];var params = input['bodyParams'];var method = \"POST\"; var form = document.createElement(\"form\"); form.setAttribute(\"method\", method);   form.setAttribute(\"action\", sourceURI); var jsonObj = JSON.parse(params);for(var key in jsonObj) { if(jsonObj.hasOwnProperty(key)) { var hiddenField = document.createElement(\"input\");   hiddenField.setAttribute(\"type\", \"hidden\");    hiddenField.setAttribute(\"name\", key);      hiddenField.setAttribute(\"value\", jsonObj[key]);          form.appendChild(hiddenField); } } document.body.appendChild(form);form.submit(); }   </script>  </head> <body></body> </html>")) {
                try {
                    c48128MuG.A01.evaluateJavascript(String.format("post(%s)", AnonymousClass001.A15().put("inlineUrl", strA11).put("bodyParams", strA112).toString()), null);
                } catch (JSONException e) {
                    AbstractC36971HgL.A03("json exception body params needs to be in json format", e);
                }
            }
            C48082MtJ c48082MtJ = c48128MuG.A02;
            c48082MtJ.A02 = str;
            if (c48082MtJ.A03) {
                c48082MtJ.A00.A04(c48128MuG.A01.canGoBack());
            }
            InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(52);
            if (interfaceC44543KyPAnO != null) {
                AbstractC36766Hcw.A01(htz, c48128MuG.A03, AbstractC44812L6r.A0w(str), interfaceC44543KyPAnO);
            }
            if (string != null) {
                c48128MuG.A01.evaluateJavascript(string, null);
            }
        }
    }

    @Override // p000X.C21370rX
    public void A06(WebView webView, String str, Bitmap bitmap) {
        super.A06(webView, str, bitmap);
        C48128MuG c48128MuG = this.A00;
        if (c48128MuG != null) {
            HTZ htz = c48128MuG.A04;
            InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(51);
            if (interfaceC44543KyPAnO != null) {
                AbstractC36766Hcw.A01(htz, c48128MuG.A03, AbstractC44812L6r.A0w(str), interfaceC44543KyPAnO);
            }
            if (htz.getBoolean(44, true)) {
                InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
                C48082MtJ c48082MtJ = c48128MuG.A02;
                if (!str.equals(c48082MtJ.A02) && interfaceC44543KyPA0A != null) {
                    AbstractC36766Hcw.A01(htz, c48128MuG.A03, AbstractC44812L6r.A0w(str), interfaceC44543KyPA0A);
                }
                InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(48);
                if (!str.equals(c48082MtJ.A02) && interfaceC44543KyPAnO2 != null) {
                    C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
                    c36443HSzA0Y.A04(str, 0);
                    C118825ig c118825ig = c48128MuG.A03;
                    c36443HSzA0Y.A04(c118825ig, 1);
                    AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0Y, interfaceC44543KyPAnO2);
                }
                BloksWebViewMfaController bloksWebViewMfaController = c48082MtJ.A01;
                if (bloksWebViewMfaController != null) {
                    String strA00 = AbstractC47069Mbn.A00(str);
                    InterfaceC12540aG interfaceC12540aG = bloksWebViewMfaController.A02;
                    String strA01 = AbstractC104534v3.A01();
                    C48131MuJ c48131MuJ = new C48131MuJ();
                    c48131MuJ.A04 = strA01;
                    c48131MuJ.A01 = null;
                    c48131MuJ.A02 = strA00;
                    c48131MuJ.A00 = null;
                    c48131MuJ.A03 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    NKm nKm = new NKm(interfaceC12540aG, c48131MuJ);
                    C45173LUq c45173LUq = bloksWebViewMfaController.A05;
                    InterfaceC44213Ksv interfaceC44213Ksv = c45173LUq.A02.A00;
                    if (interfaceC44213Ksv instanceof MfaRequestHandler) {
                        MfaRequestHandler mfaRequestHandler = (MfaRequestHandler) interfaceC44213Ksv;
                        mfaRequestHandler.A02 = nKm;
                        MfaPlatformCredentialManager mfaPlatformCredentialManager = mfaRequestHandler.A03;
                        if (mfaPlatformCredentialManager != null) {
                            mfaPlatformCredentialManager.A00 = nKm;
                            mfaPlatformCredentialManager.A04.A01 = nKm;
                        }
                    }
                    c45173LUq.A03(bloksWebViewMfaController.A07, false);
                    LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(bloksWebViewMfaController.A01);
                    AbstractC63382tr abstractC63382trA05 = AbstractC43031uk.A05(false);
                    C24750yX.A0C(abstractC63382trA05);
                    AbstractC42681u7.A02(null, abstractC63382trA05, new C43311Kcy(bloksWebViewMfaController, str, null, 13), lifecycleScope, 2);
                }
            }
        }
    }

    @Override // p000X.InterfaceC21420rc
    public boolean AP7(WebView webView, String str) {
        C48128MuG c48128MuG = this.A00;
        if (c48128MuG == null) {
            return false;
        }
        HTZ htz = c48128MuG.A04;
        if (htz.getBoolean(44, true)) {
            return false;
        }
        InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
        C48082MtJ c48082MtJ = c48128MuG.A02;
        if (!str.equals(c48082MtJ.A02) && interfaceC44543KyPA0A != null) {
            AbstractC36766Hcw.A01(htz, c48128MuG.A03, AbstractC44812L6r.A0x(str), interfaceC44543KyPA0A);
        }
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(48);
        if (str.equals(c48082MtJ.A02) || interfaceC44543KyPAnO == null) {
            return false;
        }
        C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(str);
        C118825ig c118825ig = c48128MuG.A03;
        c36443HSzA0k.A04(c118825ig, 1);
        AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0k, interfaceC44543KyPAnO);
        return false;
    }
}
