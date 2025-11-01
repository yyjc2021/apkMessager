package com.facebook.messaging.privacycheckup.privacycheckupsetting;

import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.AbstractC26475CeA;
import p000X.C18P;

/* loaded from: classes6.dex */
public final class PrivacyCheckupSettingsActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        A3F();
        A3G(AbstractC26475CeA.A00(C18P.A0i(), getIntent().getStringExtra("trigger")));
    }
}
