package com.facebook.messaging.wellbeing.harmfulcontent.safewebsitebrowsing.activity;

import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.B42;
import p000X.C18N;

/* loaded from: classes6.dex */
public final class SafeBrowsingActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        A3F();
        Bundle bundleA0G = C18N.A0G();
        B42 b42 = new B42();
        bundleA0G.putString("ENTRYPOINT", "advanced_safe_browsing_qp");
        b42.setArguments(bundleA0G);
        A3G(b42);
    }
}
