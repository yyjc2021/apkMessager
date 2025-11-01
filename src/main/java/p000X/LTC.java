package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.webview.model.PaymentsWebViewOnlinePaymentParams;
import com.facebook.payments.webview.model.PaymentsWebViewParams;
import com.facebook.webview.FacebookWebViewDoNotUse;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Stack;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LTC extends C62082rd implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "PaymentsWebViewFragment";
    public FrameLayout A00;
    public ProgressBar A01;
    public FbUserSession A02;
    public HTL A03;
    public PaymentsLoggingSessionData A04;
    public InterfaceC50538OXm A05;
    public N18 A06;
    public PaymentsWebViewOnlinePaymentParams A07;
    public PaymentsWebViewParams A08;
    public String A09;
    public NOr A0A;
    public final C0M4 A0B = AbstractC93744aC.A0G();
    public final NMB A0C = AbstractC44814L6t.A0X();

    public static void A01(LTC ltc, String str) {
        ltc.A0C.A04(PaymentsFlowStep.A06, ltc.A04, str);
    }

    public static boolean A02(LTC ltc, String str, String str2) {
        try {
            URI uri = new URI(str2);
            URI uri2 = new URI(str);
            if (uri.getScheme().equals(uri2.getScheme()) && uri.getHost().equals(uri2.getHost()) && uri.getPath().equals(uri2.getPath())) {
                if (ltc.A08.A02().A06) {
                    if (uri.getQuery().equals(uri2.getQuery())) {
                    }
                }
                return true;
            }
            return false;
        } catch (URISyntaxException e) {
            AbstractC19000nL.A04(__redex_internal_original_name, "URI comparison failed between %s and %s", e, str2, str);
            return false;
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = ECJ.A09(this);
        this.A03 = AbstractC36435HSq.A0s(642);
        this.A0A = AbstractC44814L6t.A0W();
        PaymentsWebViewParams paymentsWebViewParams = (PaymentsWebViewParams) requireArguments().getParcelable("payments_webview_params");
        this.A08 = paymentsWebViewParams;
        this.A07 = paymentsWebViewParams.A02();
        this.A09 = paymentsWebViewParams.A05;
        PaymentsLoggingSessionData paymentsLoggingSessionDataA00 = paymentsWebViewParams.A00();
        this.A04 = paymentsLoggingSessionDataA00;
        this.A0C.A03(bundle, PaymentsFlowStep.A28, paymentsLoggingSessionDataA00, paymentsWebViewParams.A01());
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        WebView webView;
        A01(this, "payflows_cancel");
        N18 n18 = this.A06;
        Stack stack = n18.A0C;
        if (stack.empty() || (webView = (WebView) stack.peek()) == null) {
            return false;
        }
        if (webView.canGoBack()) {
            webView.goBack();
            return true;
        }
        if (n18.A0C.size() <= 1) {
            return false;
        }
        N18.A00(n18);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1835032291);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0614);
        C0DX.A08(-957676197, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1854758219);
        super.onDestroyView();
        N18 n18 = this.A06;
        while (!n18.A0C.empty()) {
            N18.A00(n18);
        }
        n18.A01.removeAllViews();
        this.A00 = null;
        this.A01 = null;
        C0DX.A08(1968321497, iA02);
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        boolean zBooleanValue = this.A08.A04.booleanValue();
        int i = R.id._name_removed__res_0x7f0b10ec;
        if (zBooleanValue) {
            i = R.id._name_removed__res_0x7f0b10ed;
        }
        this.A01 = (ProgressBar) AbstractC22352AkD.A07(this, i);
        this.A00 = (FrameLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b10f1);
        HTL htl = this.A03;
        FbUserSession fbUserSession = this.A02;
        AnonymousClass066.A00(fbUserSession);
        Context contextRequireContext = requireContext();
        ProgressBar progressBar = this.A01;
        FrameLayout frameLayout = this.A00;
        PaymentsWebViewParams paymentsWebViewParams = this.A08;
        AbstractC272018e.A0F(htl);
        try {
            N18 n18 = new N18();
            n18.A0C = new Stack();
            n18.A05 = (AnonymousClass497) C272118f.A01(65648);
            n18.A04 = (C4BJ) C272118f.A01(66262);
            n18.A03 = (C43Z) AbstractC272018e.A05(32928);
            n18.A08 = AbstractC93744aC.A0G();
            n18.A07 = C271818c.A00(16431);
            n18.A06 = fbUserSession;
            n18.A00 = contextRequireContext;
            n18.A09 = (N0J) AbstractC272018e.A07(contextRequireContext, 115391);
            n18.A02 = progressBar;
            n18.A01 = frameLayout;
            n18.A0B = paymentsWebViewParams;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A06 = n18;
            n18.A0A = new C47826Mot(this);
            String str = this.A07.A03;
            FbUserSession fbUserSession2 = this.A02;
            AnonymousClass066.A00(fbUserSession2);
            FacebookWebViewDoNotUse facebookWebViewDoNotUseA01 = n18.A01(fbUserSession2, str);
            facebookWebViewDoNotUseA01.getSettings().setJavaScriptEnabled(true);
            facebookWebViewDoNotUseA01.addJavascriptInterface(new C48279MyW(this), "ReadHtml");
            PaymentsWebViewOnlinePaymentParams paymentsWebViewOnlinePaymentParams = this.A07;
            if (paymentsWebViewOnlinePaymentParams.A02.equals("POST")) {
                String str2 = paymentsWebViewOnlinePaymentParams.A00;
                try {
                    facebookWebViewDoNotUseA01.postUrl(str, str2.getBytes("UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    AbstractC19000nL.A04(__redex_internal_original_name, "Failed to encode POST data with UTF-8 encoding: %s", e, str2);
                    C18N.A0I(this.A0B).DBI(__redex_internal_original_name, AbstractC10760Rg.A0Z("Unsupported Encoding Exception for post data: ", str2));
                }
            } else {
                facebookWebViewDoNotUseA01.loadUrl(str);
            }
            PaymentsTitleBarViewStub paymentsTitleBarViewStub = (PaymentsTitleBarViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b10f4);
            if (!this.A08.A03.booleanValue()) {
                paymentsTitleBarViewStub.setVisibility(8);
                return;
            }
            AnonymousClass066.A00(this.A02);
            ViewGroup viewGroup = (ViewGroup) this.mView;
            O11 o11 = new O11(this, 8);
            paymentsTitleBarViewStub.A01(viewGroup, MG6.A03, PaymentsTitleBarStyle.A05, o11);
            paymentsTitleBarViewStub.A06.D5Z(this.A09);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
