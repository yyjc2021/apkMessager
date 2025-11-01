package com.facebook.messaging.business.plugins.suggestedreply.settings.mesettings;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.io.Serializable;
import p000X.AbstractC36434HSp;
import p000X.C18N;
import p000X.C38821Iab;

/* loaded from: classes7.dex */
public class SuggestedReplySettingsActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        C38821Iab c38821Iab = new C38821Iab();
        Bundle bundleA0G = C18N.A0G();
        Intent intent = getIntent();
        String strA00 = AbstractC36434HSp.A00(56);
        Serializable serializableExtra = intent.getSerializableExtra(strA00);
        Serializable serializableExtra2 = getIntent().getSerializableExtra(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
        bundleA0G.putSerializable(strA00, serializableExtra);
        bundleA0G.putSerializable(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, serializableExtra2);
        c38821Iab.setArguments(bundleA0G);
        setTitle(2132033718);
        A3F();
        A3H(c38821Iab, false);
    }
}
