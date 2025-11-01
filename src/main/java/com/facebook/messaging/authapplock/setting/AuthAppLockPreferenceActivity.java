package com.facebook.messaging.authapplock.setting;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.C0M4;
import p000X.C1UO;
import p000X.C1UP;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C461120t;
import p000X.F4H;
import p000X.GDC;

/* loaded from: classes7.dex */
public final class AuthAppLockPreferenceActivity extends MessengerSettingActivity {
    public final C273418w A02 = C273518x.A00(67647);
    public final C273418w A01 = C273518x.A00(67665);
    public final C273418w A00 = C273318u.A00(98425);

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        A3F();
        A3H(new F4H(), false);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 211 && i2 == -1) {
            ((C1UO) this.A01.A00.get()).A00(true);
            C0M4 c0m4 = this.A02.A00;
            ((C461120t) c0m4.get()).A07.set(true);
            GDC gdc = (GDC) C273418w.A0D(this.A00);
            A2g();
            gdc.A00(-1L, C273418w.A0B(((C1UO) r2.get()).A03).Atr(C1UP.A04, 60));
            ((C461120t) c0m4.get()).A01();
            ((C461120t) c0m4.get()).A04(this);
        }
    }
}
