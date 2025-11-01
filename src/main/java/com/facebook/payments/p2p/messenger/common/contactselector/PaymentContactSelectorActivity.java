package com.facebook.payments.p2p.messenger.common.contactselector;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import p000X.AbstractC08940Hq;
import p000X.AbstractC1072652a;
import p000X.C0A7;
import p000X.C0X0;
import p000X.ECF;
import p000X.ECH;
import p000X.EWC;
import p000X.ViewOnClickListenerC34509Gah;

/* loaded from: classes7.dex */
public class PaymentContactSelectorActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e05f9);
        PaymentContactSelectorConfiguration paymentContactSelectorConfiguration = (PaymentContactSelectorConfiguration) getIntent().getParcelableExtra("contact_selector_config");
        if (paymentContactSelectorConfiguration != null) {
            C0X0 c0x0BH4 = BH4();
            C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
            String stringExtra = getIntent().getStringExtra(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
            Bundle bundleExtra = getIntent().getBundleExtra("extras_bundle");
            EWC ewc = new EWC();
            Bundle bundleA04 = ECH.A04(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, stringExtra);
            bundleA04.putParcelable("contact_selector_config", paymentContactSelectorConfiguration);
            bundleA04.putBundle("extras_bundle", bundleExtra);
            ewc.setArguments(bundleA04);
            c0a7A0F.A0O(ewc, R.id._name_removed__res_0x7f0b10ce);
            c0a7A0F.A07();
            c0x0BH4.A0s();
            Toolbar toolbar = (Toolbar) A2e(R.id._name_removed__res_0x7f0b10cc);
            toolbar.A0S(paymentContactSelectorConfiguration.A00);
            toolbar.A0P(ViewOnClickListenerC34509Gah.A00(this, 28));
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 100 && i2 == -1) {
            finish();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        AbstractC1072652a.A00(this);
    }
}
