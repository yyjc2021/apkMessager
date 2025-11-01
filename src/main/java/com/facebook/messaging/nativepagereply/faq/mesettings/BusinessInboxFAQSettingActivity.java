package com.facebook.messaging.nativepagereply.faq.mesettings;

import android.os.Bundle;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.C18N;
import p000X.C24750yX;
import p000X.F4J;

/* loaded from: classes7.dex */
public final class BusinessInboxFAQSettingActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("faq_creation_activity_entry_point");
        if (!C24750yX.areEqual(stringExtra, "inbox_qp") && !C24750yX.areEqual(stringExtra, "me_settings") && !C24750yX.areEqual(stringExtra, "message_action")) {
            stringExtra = XplatRemoteAsset.UNKNOWN;
        }
        super.A31(bundle);
        A3F();
        F4J f4j = new F4J();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("arg_entry_point", stringExtra);
        f4j.setArguments(bundleA0G);
        A3H(f4j, false);
    }
}
