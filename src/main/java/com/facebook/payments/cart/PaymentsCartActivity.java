package com.facebook.payments.cart;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.cart.model.PaymentsCartParams;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC44814L6t;
import p000X.C0A7;
import p000X.C18N;
import p000X.C272118f;
import p000X.C45150LTe;
import p000X.C47793MoM;
import p000X.C48273MyQ;
import p000X.LTF;
import p000X.NOF;

/* loaded from: classes9.dex */
public class PaymentsCartActivity extends FbFragmentActivity {
    public C45150LTe A00;
    public LTF A01;
    public PaymentsCartParams A02;
    public NOF A03;
    public final C47793MoM A04 = new C47793MoM(this);
    public final C48273MyQ A05 = (C48273MyQ) C272118f.A01(132150);

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        if (fragment instanceof LTF) {
            ((LTF) fragment).A04 = this.A04;
        } else if (fragment instanceof C45150LTe) {
            ((C45150LTe) fragment).A05 = this.A04;
        }
        super.A2d(fragment);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e01e1);
        if (this.A00 == null) {
            PaymentsCartParams paymentsCartParams = this.A02;
            C45150LTe c45150LTe = new C45150LTe();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("payments_cart_params", paymentsCartParams);
            c45150LTe.setArguments(bundleA0G);
            this.A00 = c45150LTe;
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0P(this.A00, R.id._name_removed__res_0x7f0b08f6);
            c0a7A0F.A06();
        }
        NOF.A02(this, this.A02.A00.paymentsDecoratorAnimation);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A03 = AbstractC44814L6t.A0V();
        PaymentsCartParams paymentsCartParams = (PaymentsCartParams) AbstractC22356AkH.A0B(this).getParcelable("payments_cart_params");
        this.A02 = paymentsCartParams;
        this.A03.A05(this, paymentsCartParams.A00.paymentsTitleBarStyle);
        if (bundle == null) {
            this.A05.A00.clear();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        PaymentsCartParams paymentsCartParams = this.A02;
        if (paymentsCartParams != null) {
            NOF.A01(this, paymentsCartParams.A00.paymentsDecoratorAnimation);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (this.A00.isVisible()) {
            this.A00.Bqr();
            C45150LTe.A03(this.A00);
        } else if (this.A01.isVisible()) {
            this.A01.Bqr();
        }
        super.onBackPressed();
    }
}
