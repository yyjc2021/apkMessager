package com.facebook.payments.form;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.form.model.PaymentsFormParams;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.C0A7;
import p000X.C18N;
import p000X.LTA;
import p000X.NOF;

/* loaded from: classes9.dex */
public class PaymentsFormActivity extends FbFragmentActivity {
    public PaymentsFormParams A00;
    public NOF A01;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0049);
        if (bundle == null && BH4().A0a("payments_form_fragment_tag") == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            PaymentsFormParams paymentsFormParams = this.A00;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("extra_payments_form_params", paymentsFormParams);
            LTA lta = new LTA();
            lta.setArguments(bundleA0G);
            c0a7A0F.A0T(lta, "payments_form_fragment_tag", R.id._name_removed__res_0x7f0b08f5);
            c0a7A0F.A06();
        }
        NOF.A02(this, this.A00.A00.paymentsDecoratorAnimation);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A01 = AbstractC44814L6t.A0V();
        PaymentsFormParams paymentsFormParams = (PaymentsFormParams) AbstractC22356AkH.A0B(this).getParcelable("extra_payments_form_params");
        this.A00 = paymentsFormParams;
        this.A01.A05(this, paymentsFormParams.A00.paymentsTitleBarStyle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        NOF.A01(this, this.A00.A00.paymentsDecoratorAnimation);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AbstractC44815L6u.A15(BH4(), "payments_form_fragment_tag");
        super.onBackPressed();
    }
}
