package com.facebook.payments.picker;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.picker.model.PickerScreenConfig;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.C0A7;
import p000X.C18N;
import p000X.C45149LTd;
import p000X.NOF;

/* loaded from: classes9.dex */
public class PickerScreenActivity extends FbFragmentActivity {
    public NOF A00;
    public PickerScreenConfig A01;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e01e1);
        PaymentsDecoratorParams paymentsDecoratorParams = this.A01.B5Y().styleParams.paymentsDecoratorParams;
        NOF.A03(this, paymentsDecoratorParams.paymentsTitleBarStyle, paymentsDecoratorParams.isFullScreenModal);
        if (bundle == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            PickerScreenConfig pickerScreenConfig = this.A01;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("extra_picker_screen_config", pickerScreenConfig);
            C45149LTd c45149LTd = new C45149LTd();
            c45149LTd.setArguments(bundleA0G);
            c0a7A0F.A0T(c45149LTd, "picker_screen_fragment_tag", R.id._name_removed__res_0x7f0b08f6);
            c0a7A0F.A06();
        }
        NOF.A02(this, this.A01.B5Y().styleParams.paymentsDecoratorParams.paymentsDecoratorAnimation);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A00 = AbstractC44814L6t.A0V();
        this.A01 = (PickerScreenConfig) AbstractC22356AkH.A0B(this).getParcelable("extra_picker_screen_config");
        NOF nof = this.A00;
        FbUserSession fbUserSessionA2g = A2g();
        PaymentsDecoratorParams paymentsDecoratorParams = this.A01.B5Y().styleParams.paymentsDecoratorParams;
        nof.A04(this, fbUserSessionA2g, paymentsDecoratorParams.paymentsTitleBarStyle, paymentsDecoratorParams.isFullScreenModal);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        PickerScreenConfig pickerScreenConfig = this.A01;
        if (pickerScreenConfig != null) {
            NOF.A01(this, pickerScreenConfig.B5Y().styleParams.paymentsDecoratorParams.paymentsDecoratorAnimation);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AbstractC44815L6u.A15(BH4(), "picker_screen_fragment_tag");
        super.onBackPressed();
    }
}
