package p000X;

import android.os.Bundle;
import android.text.TextWatcher;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LSu extends C62082rd {
    public static final String __redex_internal_original_name = "PaymentInputControllerFragment";
    public TextWatcher A00;
    public TextWatcher A01;
    public OXj A02;
    public PaymentFormEditTextView A03;
    public InterfaceC50522OWq A04;
    public boolean A06 = false;
    public boolean A05 = false;

    public void A1X() {
        if (this.A04 == null || AbstractC29281Ij.A0A(AbstractC22356AkH.A0p(this.A03.A02))) {
            return;
        }
        A1Y(!A1Z());
    }

    public void A1Y(boolean z) {
        this.A06 = z;
        PaymentFormEditTextView paymentFormEditTextView = this.A03;
        boolean z2 = paymentFormEditTextView.A04;
        if (!z) {
            if (z2) {
                this.A02.BuV();
            }
            PaymentFormEditTextView paymentFormEditTextView2 = this.A03;
            paymentFormEditTextView2.A0Y(null);
            paymentFormEditTextView2.A0e(false);
            return;
        }
        if (z2) {
            OXj oXj = this.A02;
            oXj.CTr(oXj != null ? this.A04.Amg(oXj.AtP()) : null);
        } else {
            OXj oXj2 = this.A02;
            paymentFormEditTextView.A0m(oXj2 != null ? this.A04.Amg(oXj2.AtP()) : null);
        }
    }

    public boolean A1Z() {
        OXj oXj = this.A02;
        if (oXj != null && !this.A03.A05) {
            OUY ouyAtP = oXj.AtP();
            if (!this.A05 || !ouyAtP.AtM().isEmpty()) {
                return this.A04.BYP(ouyAtP);
            }
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(1877085347);
        super.onActivityCreated(bundle);
        if (bundle != null) {
            this.A06 = AbstractC44810L6p.A1S(bundle, "form_input_has_error");
        }
        C0DX.A08(363686176, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("form_input_has_error", this.A06);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-796196888);
        super.onStart();
        Preconditions.checkNotNull(this.A03);
        TextWatcher c48778Naq = this.A00;
        if (c48778Naq == null) {
            c48778Naq = new C48778Naq(this, 29);
        }
        this.A00 = c48778Naq;
        InterfaceC50522OWq c49762Nxq = this.A04;
        if (c49762Nxq == null) {
            c49762Nxq = new C49762Nxq();
        }
        this.A04 = c49762Nxq;
        TextWatcher c48778Naq2 = this.A01;
        if (c48778Naq2 == null) {
            c48778Naq2 = new C48778Naq(this, 30);
        }
        this.A01 = c48778Naq2;
        this.A03.setOnFocusChangeListener(new ViewOnFocusChangeListenerC48821NbY(this, 1));
        AbstractC44813L6s.A0s(this.A00, this.A03);
        AbstractC44813L6s.A0s(this.A01, this.A03);
        A1Y(this.A06);
        C0DX.A08(969908338, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(1676422288);
        super.onStop();
        PaymentFormEditTextView paymentFormEditTextView = this.A03;
        paymentFormEditTextView.A02.removeTextChangedListener(this.A00);
        PaymentFormEditTextView paymentFormEditTextView2 = this.A03;
        paymentFormEditTextView2.A02.removeTextChangedListener(this.A01);
        C0DX.A08(-1389508944, iA02);
    }
}
