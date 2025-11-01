package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.orca.R;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.VerifyField;

/* loaded from: classes9.dex */
public final class Ly5 extends LTH {
    public static final String __redex_internal_original_name = "CardFormWithBillingAddressFragment";
    public LinearLayout A00;
    public FbUserSession A01;
    public PaymentFormEditTextView A02;
    public PaymentFormEditTextView A03;
    public PaymentFormEditTextView A04;

    public static void A05(Ly5 ly5) {
        boolean zA0C = ly5.A0F.A0C(ly5.A0A, VerifyField.ADDRESS);
        PaymentFormEditTextView paymentFormEditTextView = ly5.A04;
        int iA01 = AbstractC165627oS.A01(zA0C ? 1 : 0);
        paymentFormEditTextView.setVisibility(iA01);
        ly5.A02.setVisibility(iA01);
        ly5.A03.setVisibility(iA01);
        boolean zEquals = Country.A01.equals(ly5.A0A);
        PaymentFormEditTextView paymentFormEditTextView2 = ly5.A03;
        Resources resourcesA05 = AbstractC93744aC.A05(ly5);
        if (zEquals) {
            AbstractC44814L6t.A12(resourcesA05, paymentFormEditTextView2, 2132023551);
            PaymentFormEditTextView paymentFormEditTextView3 = ly5.A03;
            ly5.getResources();
            paymentFormEditTextView3.A0k(2);
            AbstractC44813L6s.A16(ly5.A03, 4097);
        } else {
            AbstractC44814L6t.A12(resourcesA05, paymentFormEditTextView2, 2132029172);
            ly5.A03.A0k(Integer.MAX_VALUE);
        }
        AbstractC44814L6t.A12(AbstractC93744aC.A05(ly5), ly5.A04, 2132023549);
        AbstractC44814L6t.A12(AbstractC93744aC.A05(ly5), ly5.A02, 2132023550);
        AbstractC44813L6s.A16(ly5.A04, 8193);
        AbstractC44813L6s.A16(ly5.A02, 8193);
    }

    @Override // p000X.LTH, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = ECJ.A09(this);
    }

    @Override // p000X.LTH
    public void A1X() {
        super.A1X();
        this.A04.setEnabled(true);
        this.A02.setEnabled(true);
        this.A03.setEnabled(true);
    }

    @Override // p000X.LTH
    public void A1b() {
        super.A1b();
        this.A04.A0l("");
        this.A02.A0l("");
        this.A03.A0l("");
    }

    @Override // p000X.LTH
    public void A1c() {
        super.A1c();
        this.A04.setEnabled(false);
        this.A02.setEnabled(false);
        this.A03.setEnabled(false);
    }

    @Override // p000X.LTH
    public void A1d() {
        super.A1d();
        if (this.A0i) {
            this.A04.A0j();
            this.A02.A0j();
            this.A03.A0j();
        }
    }

    @Override // p000X.LTH
    public void A1e() {
        super.A1e();
        this.A00.setPadding(0, 0, 0, 0);
        this.A04.setPadding(0, 0, 0, 0);
        this.A02.setPadding(0, 0, 0, 0);
        this.A03.setPadding(0, 0, 0, 0);
    }

    @Override // p000X.LTH
    public void A1g(Integer num) {
        PaymentFormEditTextView paymentFormEditTextView;
        int iIntValue = num.intValue();
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                if (iIntValue != 6) {
                    super.A1g(num);
                    return;
                } else if (this.A03.getVisibility() != 0) {
                    return;
                } else {
                    paymentFormEditTextView = this.A03;
                }
            } else if (this.A02.getVisibility() != 0) {
                return;
            } else {
                paymentFormEditTextView = this.A02;
            }
        } else if (this.A04.getVisibility() != 0) {
            return;
        } else {
            paymentFormEditTextView = this.A04;
        }
        this.A0V.A03(paymentFormEditTextView);
    }

    @Override // p000X.LTH
    public void A1h(Integer num) {
        super.A1h(num);
    }

    @Override // p000X.LTH
    public void A1j(Integer num, String str, boolean z) {
        PaymentFormEditTextView paymentFormEditTextView;
        int iIntValue = num.intValue();
        if (iIntValue == 4) {
            paymentFormEditTextView = this.A04;
        } else if (iIntValue == 5) {
            paymentFormEditTextView = this.A02;
        } else {
            if (iIntValue != 6) {
                super.A1j(num, str, z);
                return;
            }
            paymentFormEditTextView = this.A03;
        }
        if (!z) {
            paymentFormEditTextView.A0m(str);
        } else {
            paymentFormEditTextView.A0Y(null);
            paymentFormEditTextView.A0e(false);
        }
    }

    @Override // p000X.LTH
    public void A1k(boolean z, Integer num) {
        super.A1k(z, num);
    }

    @Override // p000X.LTH, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1647906886);
        super.onDestroyView();
        this.A00 = null;
        this.A04 = null;
        this.A02 = null;
        this.A03 = null;
        C0DX.A08(2102776620, iA02);
    }

    @Override // p000X.LTH, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        this.A00 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0223);
        this.A04 = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0227);
        this.A02 = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0224);
        this.A03 = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0226);
        A05(this);
        super.onViewCreated(view, bundle);
        C48849Nc3 c48849Nc3 = new C48849Nc3(this, 8);
        this.A04.A02.setOnEditorActionListener(c48849Nc3);
        this.A02.A02.setOnEditorActionListener(c48849Nc3);
        this.A03.A02.setOnEditorActionListener(c48849Nc3);
        FbPaymentCard fbPaymentCard = CardFormParams.A02(this.A0F).fbPaymentCard;
        if (CardFormParams.A02(this.A0F).showOnlyErroredFields && fbPaymentCard != null && !fbPaymentCard.BN0().isEmpty()) {
            PaymentFormEditTextView paymentFormEditTextView = this.A04;
            if (paymentFormEditTextView != null) {
                paymentFormEditTextView.setVisibility(8);
            }
            PaymentFormEditTextView paymentFormEditTextView2 = this.A02;
            if (paymentFormEditTextView2 != null) {
                paymentFormEditTextView2.setVisibility(8);
            }
            PaymentFormEditTextView paymentFormEditTextView3 = this.A03;
            if (paymentFormEditTextView3 != null) {
                paymentFormEditTextView3.setVisibility(8);
            }
            C4GG it = fbPaymentCard.BN0().iterator();
            while (it.hasNext()) {
                if (it.next() == VerifyField.ADDRESS) {
                    this.A04.setVisibility(0);
                    this.A02.setVisibility(0);
                    this.A03.setVisibility(0);
                }
            }
            this.A04.A0i();
            this.A02.A0i();
            this.A03.A0i();
            this.A04.A0i();
            this.A02.A0i();
            this.A03.A0i();
        }
        AbstractC44813L6s.A0s(new C48778Naq(this, 26), this.A04);
        AbstractC44813L6s.A0s(new C48778Naq(this, 27), this.A02);
        AbstractC44813L6s.A0s(new C48778Naq(this, 28), this.A03);
    }
}
