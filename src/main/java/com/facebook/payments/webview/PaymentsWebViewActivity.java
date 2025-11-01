package com.facebook.payments.webview;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.webview.model.PaymentsWebViewParams;
import com.google.common.base.Preconditions;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC44814L6t;
import p000X.C0A7;
import p000X.C18N;
import p000X.C49771Nxz;
import p000X.LTC;
import p000X.NOF;

/* loaded from: classes9.dex */
public class PaymentsWebViewActivity extends FbFragmentActivity {
    public NOF A00;
    public LTC A01;

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof LTC) {
            ((LTC) fragment).A05 = new C49771Nxz(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e062c);
        PaymentsWebViewParams paymentsWebViewParams = (PaymentsWebViewParams) getIntent().getParcelableExtra("payments_webview_params");
        if (paymentsWebViewParams.A07) {
            setRequestedOrientation(1);
        }
        LTC ltc = (LTC) BH4().A0a("payments_webview_tag");
        this.A01 = ltc;
        if (ltc == null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("payments_webview_params", paymentsWebViewParams);
            LTC ltc2 = new LTC();
            ltc2.setArguments(bundleA0G);
            this.A01 = ltc2;
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0T(this.A01, "payments_webview_tag", R.id._name_removed__res_0x7f0b10f3);
            c0a7A0F.A06();
        }
        NOF.A02(this, PaymentsDecoratorAnimation.A01);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        NOF nofA0V = AbstractC44814L6t.A0V();
        this.A00 = nofA0V;
        Preconditions.checkNotNull(nofA0V);
        nofA0V.A05(this, PaymentsTitleBarStyle.A05);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        NOF.A01(this, PaymentsDecoratorAnimation.A01);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        LTC ltc = this.A01;
        if (ltc == null || !ltc.Bqr()) {
            super.onBackPressed();
            setResult(0);
            finish();
        }
    }
}
