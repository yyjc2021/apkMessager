package com.facebook.messaging.encryptedbackups.setting.infiniteretroactivebackups.activity;

import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.C18N;
import p000X.C6G;

/* loaded from: classes6.dex */
public final class EbIrbSettingsActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        C18N.A0G().putString("entry_point_key", getIntent().getStringExtra("entry_point_key"));
        A3F();
        A3G(new C6G());
    }
}
