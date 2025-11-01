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
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes9.dex */
public final class LTB extends C62082rd implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "PinConfirmationFragment";
    public OU7 A00;
    public PaymentsPinHeaderView A01;
    public FbTextView A02;
    public Context A03;
    public FbUserSession A04;
    public NNb A05;
    public PaymentPinParams A06;

    private void A01() {
        if (this.A06 != null) {
            NNb nNb = this.A05;
            AnonymousClass066.A00(this.A04);
            PaymentPinParams paymentPinParams = this.A06;
            nNb.A07(NNb.A00(paymentPinParams.A06), paymentPinParams.A09, paymentPinParams.A0A, "reenter_new_pin_page");
        }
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

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        OU7 ou7 = this.A00;
        if (ou7 == null) {
            return true;
        }
        ou7.BxK();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-68768889);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A03), viewGroup, C01932._name_removed__res_0x7f1e0603);
        C0DX.A08(-1475007726, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            view.setId(bundle2.getInt("page_id", 0));
            PaymentsPinHeaderView paymentsPinHeaderView = (PaymentsPinHeaderView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b09bc);
            this.A01 = paymentsPinHeaderView;
            paymentsPinHeaderView.A02.setText(bundle2.getString("savedTitleText", ""));
            PaymentsPinHeaderView paymentsPinHeaderView2 = this.A01;
            paymentsPinHeaderView2.A01.setText(bundle2.getString("savedSubtitleText", ""));
            FbTextView fbTextView = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0557);
            this.A02 = fbTextView;
            fbTextView.setText(bundle2.getString("savedConfirmationText", ""));
            AnonymousClass066.A00(getContext());
            PaymentsPinHeaderView paymentsPinHeaderView3 = this.A01;
            String string = getContext().getString(2132030216);
            paymentsPinHeaderView3.A00.setVisibility(0);
            paymentsPinHeaderView3.A00.setText(string);
            PaymentsPinHeaderView paymentsPinHeaderView4 = this.A01;
            ViewOnClickListenerC48815NbS viewOnClickListenerC48815NbSA00 = ViewOnClickListenerC48815NbS.A00(this, 15);
            paymentsPinHeaderView4.A00.setVisibility(0);
            paymentsPinHeaderView4.A00.setOnClickListener(viewOnClickListenerC48815NbSA00);
            this.A06 = (PaymentPinParams) bundle2.getParcelable("savedPaymentParams");
        }
        if (this.mUserVisibleHint) {
            A01();
        }
    }
}
