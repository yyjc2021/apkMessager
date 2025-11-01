package com.facebook.messaging.wellbeing.selfremediation.restrict.restrictedlist.p071ui.activity;

import android.os.Bundle;
import android.view.ViewGroup;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.AbstractC08940Hq;
import p000X.C41161r5;
import p000X.ECF;
import p000X.EVW;

/* loaded from: classes7.dex */
public final class RestrictedAccountsListActivity extends MessengerSettingActivity {
    public C41161r5 A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 != null) {
            c41161r5.A06();
        }
    }

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        C41161r5 c41161r5A03 = this.A00;
        if (c41161r5A03 == null) {
            c41161r5A03 = C41161r5.A03((ViewGroup) ECF.A0B(this), BH4(), null, false);
        }
        this.A00 = c41161r5A03;
        A3F();
        A3H(new EVW(), false);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null || !c41161r5.A07()) {
            super.onBackPressed();
        }
    }
}
