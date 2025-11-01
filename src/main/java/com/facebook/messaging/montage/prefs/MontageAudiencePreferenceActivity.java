package com.facebook.messaging.montage.prefs;

import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22360AkL;
import p000X.AbstractC25831CFz;
import p000X.AnonymousClass001;
import p000X.F4I;

/* loaded from: classes6.dex */
public final class MontageAudiencePreferenceActivity extends MessengerSettingActivity {
    public AbstractC25831CFz A00;

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        A3F();
        F4I f4i = new F4I();
        this.A00 = f4i;
        f4i.A0D = true;
        AbstractC22360AkL.A12(f4i, this);
        AbstractC25831CFz abstractC25831CFz = this.A00;
        if (abstractC25831CFz == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A3G(abstractC25831CFz);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AbstractC25831CFz abstractC25831CFz = this.A00;
        if (abstractC25831CFz == null || !abstractC25831CFz.Bqr()) {
            super.onBackPressed();
        }
    }
}
