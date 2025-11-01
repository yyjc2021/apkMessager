package com.facebook.messaging.business.bizrtc.pagertcsettings;

import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.C18N;
import p000X.F4L;

/* loaded from: classes7.dex */
public final class PageAudioAndVideoCallsSettingActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        F4L f4l = new F4L();
        Bundle bundleA0G = C18N.A0G();
        if (getIntent().getBooleanExtra("auto_turn_on", false)) {
            bundleA0G.putBoolean("auto_turn_on", true);
        }
        bundleA0G.putSerializable("rtc_settings_entrypoint", getIntent().getSerializableExtra("rtc_settings_entrypoint"));
        f4l.setArguments(bundleA0G);
        setTitle(2132030845);
        A3F();
        A3H(f4l, false);
    }
}
