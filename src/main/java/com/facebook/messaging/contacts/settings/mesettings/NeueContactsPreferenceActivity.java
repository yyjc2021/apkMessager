package com.facebook.messaging.contacts.settings.mesettings;

import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.C32965Fg9;
import p000X.F4B;

/* loaded from: classes7.dex */
public final class NeueContactsPreferenceActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setTitle(2132032956);
        A3F();
        A3H(new F4B(), false);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        ((C32965Fg9) AbstractC29061Hl.A06(AbstractC22361AkM.A0B(this), 99070)).A00();
        super.finish();
    }
}
