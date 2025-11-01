package com.facebook.messaging.nativepagereply.plugins.autoreply.deeplink;

import android.os.Bundle;
import com.facebook.messaging.nativepagereply.plugins.autoreply.nux.AutoReplyNuxFragment;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.C0X0;
import p000X.C188458uW;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class BiiMAutoReplyActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        A3F();
        C0X0 c0x0BH4 = BH4();
        C188458uW c188458uW = new C188458uW(this, 40);
        C24750yX.A0G(c0x0BH4, 0);
        AutoReplyNuxFragment autoReplyNuxFragment = new AutoReplyNuxFragment();
        autoReplyNuxFragment.A01 = c188458uW;
        autoReplyNuxFragment.A0x(c0x0BH4, "AutoReplyNuxFragment");
    }
}
