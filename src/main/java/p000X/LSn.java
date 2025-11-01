package p000X;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentsFormHeaderView;
import com.facebook.payments.p2p.model.verification.ScreenData;
import com.facebook.payments.p2p.verification.PaymentRiskVerificationActivity;
import com.facebook.resources.p103ui.FbEditText;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LSn extends C62082rd {
    public static final String __redex_internal_original_name = "RiskCardFirstSixFragment";
    public FbEditText A00;
    public C48785Nax A01;
    public C48351Mzo A02;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = (C48351Mzo) AbstractC165617oR.A0l(this, 115419);
        this.A01 = (C48785Nax) AbstractC272018e.A05(132260);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1127765505);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e06d4);
        C0DX.A08(1294559751, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2 = this.mArguments;
        Preconditions.checkNotNull(bundle2);
        ScreenData screenData = (ScreenData) bundle2.get("screen_data");
        PaymentsFormHeaderView paymentsFormHeaderView = (PaymentsFormHeaderView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b09c7);
        paymentsFormHeaderView.A00.setText(2132031844);
        int i = 0;
        paymentsFormHeaderView.A01.setText(getContext().getString(2132031843, screenData.mCardIssuer, screenData.mCardLastFour));
        ECG.A08(view, R.id._name_removed__res_0x7f0b0890).setText(AbstractC10760Rg.A12(NMg.A03(2), " ", NMg.A03(4), " ", screenData.mCardLastFour));
        FbEditText fbEditText = (FbEditText) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0a7d);
        this.A00 = fbEditText;
        C48785Nax c48785Nax = this.A01;
        c48785Nax.A00 = ' ';
        fbEditText.addTextChangedListener(c48785Nax);
        Activity activityA1Q = A1Q();
        if (activityA1Q != null) {
            this.A02.A01(activityA1Q, this.A00);
        }
        View viewA02 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0a7e);
        View viewA022 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b07d8);
        if (screenData.mPreviousAttemptFailed) {
            viewA02.setBackgroundResource(C01892.payment_text_field_error);
        } else {
            viewA02.setBackgroundResource(C01903.payment_text_field);
            i = 8;
        }
        viewA022.setVisibility(i);
        Toolbar toolbar = ((PaymentRiskVerificationActivity) ((OS0) getContext())).A00;
        toolbar.A0F().clear();
        toolbar.A0J(R.menu._name_removed__res_0x7f0f0011);
        toolbar.A0K = new C48856NcD(this, 0);
    }
}
