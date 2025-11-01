package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p093ui.PaymentsFormHeaderView;
import com.facebook.payments.p2p.model.verification.ScreenData;
import com.facebook.payments.p2p.verification.PaymentRiskVerificationActivity;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LSr extends C62082rd {
    public static final String __redex_internal_original_name = "RiskSecurityCodeFragment";
    public MenuItem A00;
    public LSu A01;
    public C48786Nay A02;
    public C49765Nxt A03;
    public FbPaymentCardType A04;
    public PaymentFormEditTextView A05;
    public C48351Mzo A06;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A06 = (C48351Mzo) AbstractC165617oR.A0l(this, 115419);
        this.A03 = (C49765Nxt) AbstractC272018e.A05(132252);
        this.A02 = (C48786Nay) AbstractC272018e.A05(115056);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2036222749);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e06d8);
        C0DX.A08(-90292649, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2 = this.mArguments;
        Preconditions.checkNotNull(bundle2);
        ScreenData screenData = (ScreenData) bundle2.get("screen_data");
        Preconditions.checkNotNull(screenData);
        this.A04 = FbPaymentCardType.forValue(screenData.mCardIssuer);
        PaymentsFormHeaderView paymentsFormHeaderView = (PaymentsFormHeaderView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b09c7);
        paymentsFormHeaderView.A00.setText(2132031872);
        paymentsFormHeaderView.A01.setText(getContext().getString(this.A04 == FbPaymentCardType.A01 ? 2132031870 : 2132031871, screenData.mCardIssuer, screenData.mCardLastFour));
        TextView textViewA08 = ECG.A08(view, R.id._name_removed__res_0x7f0b133b);
        textViewA08.setText(AbstractC10760Rg.A0Z("\u2022\u2022\u2022\u2022 \u2022\u2022\u2022\u2022 \u2022\u2022\u2022\u2022 ", screenData.mCardLastFour));
        textViewA08.setFocusable(false);
        PaymentFormEditTextView paymentFormEditTextView = (PaymentFormEditTextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b133f);
        this.A05 = paymentFormEditTextView;
        AbstractC44813L6s.A16(paymentFormEditTextView, 2);
        this.A06.A01(A1Q(), this.A05);
        LSu lSu = (LSu) getChildFragmentManager().A0a("security_code_input_controller_fragment_tag");
        this.A01 = lSu;
        if (lSu == null) {
            this.A01 = new LSu();
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            c0a7A0L.A0R(this.A01, "security_code_input_controller_fragment_tag");
            c0a7A0L.A06();
        }
        C48778Naq c48778Naq = new C48778Naq(this, 20);
        LSu lSu2 = this.A01;
        PaymentFormEditTextView paymentFormEditTextView2 = this.A05;
        lSu2.A03 = paymentFormEditTextView2;
        paymentFormEditTextView2.A02.setId(R.id._name_removed__res_0x7f0b13ff);
        LSu lSu3 = this.A01;
        lSu3.A00 = this.A02;
        lSu3.A04 = this.A03;
        lSu3.A01 = c48778Naq;
        lSu3.A02 = new NwI(this, 0);
        Toolbar toolbar = ((PaymentRiskVerificationActivity) ((OS0) getContext())).A00;
        K2O k2oA0F = toolbar.A0F();
        k2oA0F.clear();
        toolbar.A0J(R.menu._name_removed__res_0x7f0f0011);
        MenuItem menuItemFindItem = k2oA0F.findItem(R.id._name_removed__res_0x7f0b0067);
        this.A00 = menuItemFindItem;
        menuItemFindItem.setEnabled(this.A03.BYP(C49760Nxo.A00(this)));
        toolbar.A0K = new C48856NcD(this, 3);
    }
}
