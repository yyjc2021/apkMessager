package com.facebook.messaging.avatar.socialstickers.p026ui.settings;

import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import java.io.Serializable;
import p000X.AbstractC22362AkN;
import p000X.C24750yX;
import p000X.C6P;

/* loaded from: classes6.dex */
public final class AvatarUsabilitySettingActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        A3F();
        Serializable serializableExtra = getIntent().getSerializableExtra("extra_entry_point");
        C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.messaging.avatar.socialstickers.logging.PrivacyScreenEntryPoint");
        C24750yX.A0G(serializableExtra, 0);
        C6P c6p = new C6P();
        AbstractC22362AkN.A19(c6p, "arg_entry_point", serializableExtra);
        A3G(c6p);
    }
}
