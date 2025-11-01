package com.facebook.messaging.messengerprefs;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.F4T;

/* loaded from: classes7.dex */
public final class RingtonePreferenceActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        A3F();
        Intent intent = getIntent();
        Parcelable parcelableExtra = intent.getParcelableExtra("thread_key");
        String stringExtra = intent.getStringExtra("ringtone_setting_title_extra");
        String stringExtra2 = intent.getStringExtra("ringtone_prefkey_extra");
        if (stringExtra2 == null) {
            throw AnonymousClass001.A0O();
        }
        int intExtra = intent.getIntExtra("ringtone_preference_type_extra", 0);
        String stringExtra3 = intent.getStringExtra("messenger_tone_uri");
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("RINGTONE_FRAGMENT_TITLE", stringExtra);
        bundleA0G.putString("RINGTONE_PREF_KEY", stringExtra2);
        bundleA0G.putInt("RINGTONE_TYPE", intExtra);
        bundleA0G.putString("FB_RINGTONE_URI", stringExtra3);
        bundleA0G.putParcelable("THREAD_KEY", parcelableExtra);
        F4T f4t = new F4T();
        f4t.setArguments(bundleA0G);
        A3H(f4t, false);
    }
}
