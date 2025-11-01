package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.newpinv2.PaymentsPinHeaderView;
import com.facebook.resources.p103ui.FbButton;

/* loaded from: classes9.dex */
public final class LSy extends C62082rd {
    public static final String __redex_internal_original_name = "PinLockedFragment";
    public PaymentsPinHeaderView A00;
    public InterfaceC50512OWe A01;
    public FbButton A02;
    public Context A03;
    public FbUserSession A04;
    public NNb A05;
    public PaymentPinParams A06;

    private void A01() {
        if (this.A06 != null) {
            NNb nNb = this.A05;
            AnonymousClass066.A00(this.A04);
            PaymentPinParams paymentPinParams = this.A06;
            nNb.A07(NNb.A00(paymentPinParams.A06), paymentPinParams.A09, paymentPinParams.A0A, "pin_lock_page");
        }
    }

    public static void A02(LSy lSy) {
        FbButton fbButton = lSy.A02;
        if (fbButton == null || lSy.A00 == null) {
            return;
        }
        ViewOnClickListenerC48815NbS.A01(fbButton, lSy, 16);
        PaymentsPinHeaderView paymentsPinHeaderView = lSy.A00;
        ViewOnClickListenerC48815NbS viewOnClickListenerC48815NbSA00 = ViewOnClickListenerC48815NbS.A00(lSy, 17);
        paymentsPinHeaderView.A00.setVisibility(0);
        paymentsPinHeaderView.A00.setOnClickListener(viewOnClickListenerC48815NbSA00);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        if (z) {
            A01();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = AbstractC44815L6u.A0B(this);
        this.A03 = AbstractC44815L6u.A09(this);
        this.A05 = AbstractC44814L6t.A0T();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1485452816);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A03), viewGroup, C01932._name_removed__res_0x7f1e0605);
        C0DX.A08(218906381, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            view.setId(bundle2.getInt("page_id", 0));
            PaymentsPinHeaderView paymentsPinHeaderView = (PaymentsPinHeaderView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b09bc);
            this.A00 = paymentsPinHeaderView;
            paymentsPinHeaderView.A02.setText(bundle2.getString("savedTitleText", ""));
            PaymentsPinHeaderView paymentsPinHeaderView2 = this.A00;
            paymentsPinHeaderView2.A01.setText(bundle2.getString("savedSubtitleText", ""));
            this.A02 = (FbButton) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b17cf);
            A02(this);
            this.A06 = (PaymentPinParams) bundle2.getParcelable("savedPaymentParams");
        }
        if (this.mUserVisibleHint) {
            A01();
        }
    }
}
