package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.form.model.PaymentsFormParams;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class LTA extends C62082rd implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "PaymentsFormFragment";
    public FbUserSession A00;
    public InterfaceC50555OYh A01;
    public PaymentsFormParams A02;
    public PaymentsLoggingSessionData A03;
    public PaymentItemType A04;
    public InterfaceC50571OZg A05;
    public Context A06;
    public C47950Mr1 A07;
    public final AbstractC48678NGv A09 = new Lz9(this, 3);
    public final C47802MoV A08 = new C47802MoV(this);

    public static void A01(LTA lta, boolean z) {
        PaymentsFormParams paymentsFormParams = lta.A02;
        if (paymentsFormParams.A07) {
            String string = AbstractC29281Ij.A0A(paymentsFormParams.A06) ? lta.getString(2132022823) : lta.A02.A06;
            TitleBarButtonSpec titleBarButtonSpec = TitleBarButtonSpec.A0Q;
            JUQ juq = new JUQ();
            juq.A07 = string;
            juq.A08 = z;
            InterfaceC50571OZg.A01(lta.A05, juq);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = AbstractC44815L6u.A0B(this);
        ContextThemeWrapper contextThemeWrapperA09 = AbstractC44815L6u.A09(this);
        this.A06 = contextThemeWrapperA09;
        this.A07 = (C47950Mr1) C28231Dh.A01(contextThemeWrapperA09, 114978);
        PaymentsFormParams paymentsFormParams = (PaymentsFormParams) requireArguments().getParcelable("extra_payments_form_params");
        this.A02 = paymentsFormParams;
        this.A03 = paymentsFormParams.A03;
        this.A04 = paymentsFormParams.A04;
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        if (this.A03 == null) {
            return false;
        }
        InterfaceC50555OYh interfaceC50555OYh = this.A01;
        AnonymousClass066.A00(this.A00);
        interfaceC50555OYh.Bfj(this.A03, this.A04, "cancel");
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1464395626);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A06), viewGroup, C01932._name_removed__res_0x7f1e061b);
        C0DX.A08(329153327, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        CustomLinearLayout customLinearLayout = (CustomLinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1345);
        C48274MyR c48274MyR = new C48274MyR();
        c48274MyR.A00 = customLinearLayout;
        PaymentsTitleBarViewStub paymentsTitleBarViewStubA0R = AbstractC44815L6u.A0R(this);
        AnonymousClass066.A00(this.A00);
        AbstractC44814L6t.A18((ViewGroup) this.mView, this.A02.A00, paymentsTitleBarViewStubA0R, new O11(this, 3));
        InterfaceC50571OZg interfaceC50571OZg = paymentsTitleBarViewStubA0R.A06;
        this.A05 = interfaceC50571OZg;
        interfaceC50571OZg.D5Z(this.A02.A05);
        InterfaceC50571OZg.A02(this.A05, this, 3);
        A01(this, false);
        C47950Mr1 c47950Mr1 = this.A07;
        MGR mgr = this.A02.A01;
        Iterator it = c47950Mr1.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                for (InterfaceC50555OYh interfaceC50555OYh : c47950Mr1.A01) {
                    if (mgr == interfaceC50555OYh.ApT()) {
                    }
                }
                throw AnonymousClass002.A05(mgr, "No controller found for ", AnonymousClass001.A0k());
            }
            interfaceC50555OYh = (InterfaceC50555OYh) it.next();
            if (mgr == interfaceC50555OYh.ApT()) {
                break;
            }
        }
        this.A01 = interfaceC50555OYh;
        interfaceC50555OYh.D0o(this.A08);
        interfaceC50555OYh.D2e(this.A09);
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        interfaceC50555OYh.AVo(fbUserSession, c48274MyR, this.A02.A02);
        A01(this, this.A01.BVA());
        if (this.A03 != null) {
            InterfaceC50555OYh interfaceC50555OYh2 = this.A01;
            AnonymousClass066.A00(this.A00);
            interfaceC50555OYh2.Bfj(this.A03, this.A04, "display");
        }
    }
}
