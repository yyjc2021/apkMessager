package com.facebook.messaging.photos.setting;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.ECH;
import p000X.F48;

/* loaded from: classes7.dex */
public final class MessengerMediaDownloadControlActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setTitle(2132030676);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("media_download_title_extra");
        int intExtra = intent.getIntExtra("media_download_title_res_extra", 0);
        A3F();
        if (stringExtra == null) {
            stringExtra = "";
        }
        Bundle bundleA04 = ECH.A04("media_download_title_extra", stringExtra);
        bundleA04.putInt("media_download_title_res_extra", intExtra);
        F48 f48 = new F48();
        f48.setArguments(bundleA04);
        A3H(f48, false);
    }
}
