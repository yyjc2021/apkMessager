package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentsFormHeaderView;
import com.facebook.payments.p2p.verification.PaymentRiskVerificationActivity;
import com.facebook.resources.p103ui.FbEditText;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LSl extends C62082rd {
    public static final String __redex_internal_original_name = "RiskLast4SSNFragment";
    public FbEditText A00;
    public C48351Mzo A01;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = (C48351Mzo) AbstractC165617oR.A0l(this, 115419);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1122101236);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e06d6);
        C0DX.A08(-2022859052, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        PaymentsFormHeaderView paymentsFormHeaderView = (PaymentsFormHeaderView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b09c7);
        paymentsFormHeaderView.A00.setText(2132031865);
        paymentsFormHeaderView.A01.setText(2132031864);
        AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b1519).setText(AbstractC10760Rg.A0x(NMg.A03(3), " ", NMg.A03(2), " "));
        this.A00 = (FbEditText) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0c4d);
        C48351Mzo c48351Mzo = this.A01;
        Preconditions.checkNotNull(c48351Mzo);
        c48351Mzo.A01(A1Q(), this.A00);
        Object context = getContext();
        Preconditions.checkNotNull(context);
        Toolbar toolbar = ((PaymentRiskVerificationActivity) ((OS0) context)).A00;
        toolbar.A0F().clear();
        toolbar.A0J(R.menu._name_removed__res_0x7f0f0011);
        toolbar.A0K = new C48856NcD(this, 1);
    }
}
