package com.facebook.payments.p2p.verification;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.dialog.PaymentsConfirmDialogFragment;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC36440HSv;
import p000X.AbstractC44814L6t;
import p000X.C0A7;
import p000X.C18N;
import p000X.C45074LNr;
import p000X.C6UO;
import p000X.ECH;
import p000X.EnumC46601MHj;
import p000X.HQK;
import p000X.LT3;
import p000X.MLA;
import p000X.MZp;
import p000X.NjN;
import p000X.NvK;
import p000X.OS0;
import p000X.ViewOnClickListenerC48815NbS;

/* loaded from: classes9.dex */
public class PaymentRiskVerificationActivity extends FbFragmentActivity implements OS0 {
    public Toolbar A00;
    public LT3 A01;
    public String A02;
    public String A03;
    public final NjN A04 = AbstractC44814L6t.A0b();
    public final C6UO A06 = AbstractC36440HSv.A0Q();
    public final HQK A05 = new NvK(this, 5);

    @NeverInline
    public static Intent A1A(Context context, String str, String str2) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(str);
        Intent intentA0E = C18N.A0E(context, PaymentRiskVerificationActivity.class);
        intentA0E.putExtra("transaction_id", str);
        intentA0E.putExtra("recipient_id", str2);
        return intentA0E;
    }

    public static void A1B(PaymentRiskVerificationActivity paymentRiskVerificationActivity) {
        EnumC46601MHj enumC46601MHj;
        LT3 lt3 = paymentRiskVerificationActivity.A01;
        if (lt3 == null || (enumC46601MHj = lt3.A01) == null || enumC46601MHj.isTerminal || AbstractC272018e.A07(paymentRiskVerificationActivity, 69404) == null || ((User) AbstractC272018e.A07(paymentRiskVerificationActivity, 69404)).A17.equals(paymentRiskVerificationActivity.A02)) {
            paymentRiskVerificationActivity.finish();
        } else {
            PaymentsConfirmDialogFragment.A06(paymentRiskVerificationActivity.getString(2132031851), paymentRiskVerificationActivity.getString(2132031848), paymentRiskVerificationActivity.getString(2132031849), paymentRiskVerificationActivity.getString(2132031850)).A0x(paymentRiskVerificationActivity.BH4(), "risk_flow_exit_confirm_dialog_fragment_tag");
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof PaymentsConfirmDialogFragment) {
            ((PaymentsConfirmDialogFragment) fragment).A00 = this.A05;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0092);
        Toolbar toolbar = (Toolbar) A2e(R.id._name_removed__res_0x7f0b1731);
        this.A00 = toolbar;
        toolbar.A0L(2132031845);
        toolbar.A0P(ViewOnClickListenerC48815NbS.A00(this, 31));
        this.A03 = getIntent().getStringExtra("transaction_id");
        this.A02 = getIntent().getStringExtra("recipient_id");
        LT3 lt3 = (LT3) BH4().A0a("payment_risk_verification_controller_fragment_tag");
        this.A01 = lt3;
        if (lt3 == null) {
            String str = this.A03;
            String str2 = this.A02;
            LT3 lt32 = new LT3();
            Bundle bundleA04 = ECH.A04("transaction_id", str);
            bundleA04.putString("recipient_id", str2);
            lt32.setArguments(bundleA04);
            this.A01 = lt32;
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0S(this.A01, "payment_risk_verification_controller_fragment_tag", R.id._name_removed__res_0x7f0b08f5);
            c0a7A0F.A06();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        String string;
        AbstractC08940Hq.A00(this);
        if (this.A01 != null) {
            C6UO c6uo = this.A06;
            A2g();
            MZp mZpA04 = C45074LNr.A04("back_click");
            mZpA04.A01(MLA.A0Y);
            EnumC46601MHj enumC46601MHj = this.A01.A01;
            if (enumC46601MHj != null && (string = enumC46601MHj.toString()) != null) {
                mZpA04.A00.A0E("risk_step", string);
            }
            mZpA04.A08(this.A03);
            c6uo.A06(mZpA04);
        }
        A1B(this);
    }
}
