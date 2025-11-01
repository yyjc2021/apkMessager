package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.extensions.mfa.base.MfaRequestHandler;
import com.facebook.secure.securewebview.SecureWebView;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.meta.mfa.blokswebview.impl.BloksWebViewMfaController;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MEN extends AbstractC22836AsU {
    public final /* synthetic */ Collection A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MEN(C118825ig c118825ig, HTZ htz, Collection collection) {
        super(c118825ig, htz);
        this.A00 = collection;
    }

    public static FragmentActivity A05(Context context) {
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (context instanceof ContextWrapper) {
            return A05(AbstractC36435HSq.A0R(context));
        }
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        M15 m15 = new M15(context);
        AbstractC22359AkK.A19(m15);
        return m15;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        SecureWebView secureWebView = (SecureWebView) view;
        M15 m15 = (M15) secureWebView;
        m15.A00 = htz.getBoolean(49, false);
        m15.onResume();
        C48082MtJ c48082MtJ = (C48082MtJ) HYL.A06(htz, c118825ig);
        FragmentActivity fragmentActivityA05 = A05(c118825ig.A00);
        if (fragmentActivityA05 != null) {
            c48082MtJ.A00.A00 = m15;
            if (!c48082MtJ.A03) {
                c48082MtJ.A03 = true;
                fragmentActivityA05.B3B().A05(c48082MtJ.A00);
            }
            if (htz.getBoolean(57, false)) {
                List listAwH = htz.AwH(58);
                C18P.A1I(secureWebView, listAwH);
                BloksWebViewMfaController bloksWebViewMfaController = new BloksWebViewMfaController();
                bloksWebViewMfaController.A01 = fragmentActivityA05;
                bloksWebViewMfaController.A00 = secureWebView;
                Set setA0x = AbstractC12100Xa.A0x(listAwH);
                C45173LUq c45173LUq = new C45173LUq();
                ((NGH) c45173LUq).A00 = secureWebView;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c45173LUq.A01 = fragmentActivityA05;
                c45173LUq.A00 = secureWebView;
                c45173LUq.A04 = new OMU(c45173LUq, 1);
                c45173LUq.A03 = setA0x;
                C42342K3v c42342K3v = new C42342K3v();
                c42342K3v.A00 = new MfaRequestHandler(fragmentActivityA05, null, null, new C39702ItU(), "", "", 0L, false);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c45173LUq.A02 = c42342K3v;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bloksWebViewMfaController.A05 = c45173LUq;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC93754aD.A0l(65552);
                bloksWebViewMfaController.A04 = interfaceC90234Iy;
                FbUserSession fbUserSession = C19p.A07;
                bloksWebViewMfaController.A03 = C1BN.A06(interfaceC90234Iy);
                bloksWebViewMfaController.A07 = C18N.A1X(C1CO.A08(), 36326571396717733L);
                bloksWebViewMfaController.A06 = AbstractC12100Xa.A0x(C18O.A0w(C18O.A0k(C1CO.A08(), 36889521350182747L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
                bloksWebViewMfaController.A02 = AbstractC93754aD.A0K();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c48082MtJ.A01 = bloksWebViewMfaController;
                bloksWebViewMfaController.A05.A01();
            }
        }
        if (c48082MtJ.A02 == null) {
            String strA11 = AbstractC22357AkI.A11(htz, "", 38);
            boolean zEquals = "POST".equals(AbstractC22357AkI.A11(htz, "", 42).toUpperCase(Locale.US));
            Collection collection = this.A00;
            if (zEquals) {
                SecureWebView.A03(m15, AbstractC13030bB.A00, strA11, collection);
                m15.loadData("<html> <head>  <script> function post(input) { var sourceURI = input['inlineUrl'];var params = input['bodyParams'];var method = \"POST\"; var form = document.createElement(\"form\"); form.setAttribute(\"method\", method);   form.setAttribute(\"action\", sourceURI); var jsonObj = JSON.parse(params);for(var key in jsonObj) { if(jsonObj.hasOwnProperty(key)) { var hiddenField = document.createElement(\"input\");   hiddenField.setAttribute(\"type\", \"hidden\");    hiddenField.setAttribute(\"name\", key);      hiddenField.setAttribute(\"value\", jsonObj[key]);          form.appendChild(hiddenField); } } document.body.appendChild(form);form.submit(); }   </script>  </head> <body></body> </html>", "text/html", "UTF-8");
            } else {
                SecureWebView.A04(m15, AbstractC13030bB.A00, strA11, collection, null);
            }
        }
        m15.A01.A00 = new C48128MuG(this, m15, c48082MtJ, c118825ig, htz);
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        M15 m15 = (M15) ((SecureWebView) view);
        C48082MtJ c48082MtJ = (C48082MtJ) HYL.A06(htz, c118825ig);
        m15.A01.A00 = null;
        m15.onPause();
        LJx lJx = c48082MtJ.A00;
        lJx.A00 = null;
        lJx.A04(false);
        m15.stopLoading();
        m15.clearHistory();
        m15.loadData("", null, null);
    }

    @Override // p000X.AbstractC22836AsU
    public boolean A0T(HTZ htz, HTZ htz2, Object obj, Object obj2) {
        return false;
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        M15 m15 = new M15(context);
        AbstractC22359AkK.A19(m15);
        return m15;
    }
}
