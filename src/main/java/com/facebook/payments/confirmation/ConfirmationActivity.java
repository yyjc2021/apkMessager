package com.facebook.payments.confirmation;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.google.common.base.Preconditions;
import p000X.AbstractC08940Hq;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.C0A7;
import p000X.C0X0;
import p000X.C18N;
import p000X.ECF;
import p000X.LTD;
import p000X.NOF;

/* loaded from: classes9.dex */
public class ConfirmationActivity extends FbFragmentActivity {
    public ConfirmationCommonParams A00;
    public NOF A01;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e01e1);
        ConfirmationCommonParams confirmationCommonParams = this.A00;
        Preconditions.checkNotNull(this.A01);
        PaymentsDecoratorParams paymentsDecoratorParams = confirmationCommonParams.A02.A04;
        NOF.A03(this, paymentsDecoratorParams.paymentsTitleBarStyle, paymentsDecoratorParams.isFullScreenModal);
        C0X0 c0x0BH4 = BH4();
        if (bundle == null && c0x0BH4.A0a("confirmation_fragment_tag") == null) {
            C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
            ConfirmationCommonParams confirmationCommonParams2 = this.A00;
            LTD ltd = new LTD();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("confirmation_params", confirmationCommonParams2);
            ltd.setArguments(bundleA0G);
            c0a7A0F.A0T(ltd, "confirmation_fragment_tag", R.id._name_removed__res_0x7f0b08f6);
            c0a7A0F.A06();
        }
        NOF.A02(this, paymentsDecoratorParams.paymentsDecoratorAnimation);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A01 = AbstractC44814L6t.A0V();
        ConfirmationCommonParams confirmationCommonParams = (ConfirmationCommonParams) getIntent().getParcelableExtra("confirmation_params");
        this.A00 = confirmationCommonParams;
        NOF nof = this.A01;
        Preconditions.checkNotNull(nof);
        FbUserSession fbUserSessionA2g = A2g();
        PaymentsDecoratorParams paymentsDecoratorParams = confirmationCommonParams.A02.A04;
        nof.A04(this, fbUserSessionA2g, paymentsDecoratorParams.paymentsTitleBarStyle, paymentsDecoratorParams.isFullScreenModal);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        NOF.A01(this, PaymentsDecoratorAnimation.A01);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1 || i == 2 || i == 3) {
            BH4().A0a("confirmation_fragment_tag").onActivityResult(i, i2, intent);
        } else {
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AbstractC44815L6u.A15(BH4(), "confirmation_fragment_tag");
        super.onBackPressed();
    }
}
