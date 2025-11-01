package com.facebook.messaging.nativepagereply.faq.creation;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.C18N;
import p000X.C24750yX;
import p000X.F4K;

/* loaded from: classes7.dex */
public final class BusinessInboxFAQCreationActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        A3F();
        String stringExtra = getIntent().getStringExtra("faq_creation_activity_mode");
        if (!C24750yX.areEqual(stringExtra, "add") && !C24750yX.areEqual(stringExtra, "edit")) {
            stringExtra = "add";
        }
        String stringExtra2 = getIntent().getStringExtra("faq_creation_activity_entry_point");
        if (!C24750yX.areEqual(stringExtra2, "inbox_qp") && !C24750yX.areEqual(stringExtra2, "message_action") && !C24750yX.areEqual(stringExtra2, "me_settings")) {
            stringExtra2 = "me_settings";
        }
        Parcelable parcelableExtra = getIntent().getParcelableExtra("faq_creation_activity_editing_faq_model");
        if (parcelableExtra != null) {
            F4K f4k = new F4K();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("arg_mode", stringExtra);
            bundleA0G.putString("arg_entry_point", stringExtra2);
            bundleA0G.putParcelable("arg_editing_faq_model", parcelableExtra);
            f4k.setArguments(bundleA0G);
            A3H(f4k, false);
        }
    }
}
