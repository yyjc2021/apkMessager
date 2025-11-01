package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.model.verification.ScreenData;
import com.facebook.payments.p2p.verification.PaymentRiskVerificationActivity;
import com.facebook.widget.text.BetterButton;
import com.facebook.widget.text.BetterTextView;

/* loaded from: classes9.dex */
public final class LSq extends C62082rd {
    public static final String __redex_internal_original_name = "RiskIntroductionFragment";
    public FbUserSession A00;
    public C06I A01;
    public String A02;
    public BetterButton A03;
    public BetterTextView A04;
    public BetterTextView A05;
    public final C6UO A06 = AbstractC36440HSv.A0Q();

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ECJ.A09(this);
        this.A01 = AbstractC44812L6r.A0p();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1376221642);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e06d5);
        C0DX.A08(2143215018, iA02);
        return viewA0C;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        BetterTextView betterTextView;
        int i;
        this.A04 = AbstractC93764aE.A0P(view, R.id._name_removed__res_0x7f0b133c);
        Bundle bundle2 = this.mArguments;
        AnonymousClass066.A00(bundle2);
        Object obj = bundle2.get("screen_data");
        this.A02 = this.mArguments.getString("transaction_id");
        AnonymousClass066.A00(obj);
        String str = ((ScreenData) obj).mIntroReason;
        switch (str.hashCode()) {
            case -1060382265:
                if (str.equals("VERIFICATION_REASON_COMPLIANCE_LIFETIME_2000")) {
                    betterTextView = this.A04;
                    i = 2132031857;
                    betterTextView.setText(i);
                    break;
                }
                break;
            case -685003834:
                if (str.equals("VERIFICATION_REASON_RISK")) {
                    betterTextView = this.A04;
                    i = 2132031859;
                    betterTextView.setText(i);
                    break;
                }
                break;
            case -580071614:
                if (str.equals("VERIFICATION_REASON_COMPLIANCE_WEEKLY_300")) {
                    betterTextView = this.A04;
                    i = 2132031858;
                    betterTextView.setText(i);
                    break;
                }
                break;
        }
        BetterTextView betterTextViewA0P = AbstractC93764aE.A0P(view, R.id._name_removed__res_0x7f0b133e);
        this.A05 = betterTextViewA0P;
        ViewOnClickListenerC48815NbS.A01(betterTextViewA0P, this, 32);
        BetterButton betterButton = (BetterButton) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b133d);
        this.A03 = betterButton;
        ViewOnClickListenerC48815NbS.A01(betterButton, this, 33);
        Object context = getContext();
        AnonymousClass066.A00(context);
        ((PaymentRiskVerificationActivity) ((OS0) context)).A00.A0F().clear();
    }
}
