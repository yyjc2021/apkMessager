package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentsFormHeaderView;
import com.facebook.payments.p2p.model.verification.ScreenData;
import com.facebook.payments.p2p.verification.PaymentRiskVerificationActivity;
import com.facebook.resources.p103ui.FbEditText;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LSx extends C62082rd {
    public static final String __redex_internal_original_name = "RiskLegalNameBirthdayFragment";
    public DatePicker A00;
    public LinearLayout A01;
    public PaymentsFormHeaderView A02;
    public FbEditText A03;
    public FbEditText A04;
    public boolean A05;
    public C48351Mzo A06;

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public static void A01(LSx lSx) {
        Bundle bundle = lSx.mArguments;
        Preconditions.checkNotNull(bundle);
        ScreenData screenData = (ScreenData) bundle.get("screen_data");
        lSx.A02.A00.setText(2132031867);
        lSx.A02.A01.setText(2132031866);
        if (screenData == null || AbstractC29281Ij.A0A(screenData.mFirstName)) {
            lSx.A06.A01(lSx.A1Q(), lSx.A03);
        } else {
            lSx.A03.setText(screenData.mFirstName);
            lSx.A04.setText(screenData.mLastName);
        }
        lSx.A01.setVisibility(0);
        lSx.A00.setVisibility(8);
        lSx.A05 = false;
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A06 = (C48351Mzo) AbstractC165617oR.A0l(this, 115419);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1538493637);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e06d7);
        C0DX.A08(1491337141, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        this.A02 = (PaymentsFormHeaderView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b09c7);
        this.A01 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c81);
        this.A03 = (FbEditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0897);
        this.A04 = (FbEditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c4e);
        this.A00 = (DatePicker) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b022c);
        A01(this);
        Object context = getContext();
        Preconditions.checkNotNull(context);
        Toolbar toolbar = ((PaymentRiskVerificationActivity) ((OS0) context)).A00;
        toolbar.A0F().clear();
        toolbar.A0J(R.menu._name_removed__res_0x7f0f0011);
        toolbar.A0K = new C48856NcD(this, 2);
    }
}
