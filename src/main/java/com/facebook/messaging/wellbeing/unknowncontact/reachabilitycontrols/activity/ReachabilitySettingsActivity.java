package com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.activity;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import java.io.Serializable;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C32234F6n;
import p000X.C33976FzE;
import p000X.C33977FzF;
import p000X.F4C;
import p000X.F4E;

/* loaded from: classes7.dex */
public final class ReachabilitySettingsActivity extends MessengerSettingActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof C32234F6n) {
            ((F4E) fragment).A02 = new C33976FzE(this);
        } else if (fragment instanceof F4C) {
            ((F4C) fragment).A00 = new C33977FzF(this);
        }
    }

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        A3F();
        Serializable serializableExtra = getIntent().getSerializableExtra("entry_point");
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("entry_point", serializableExtra);
        C32234F6n c32234F6n = new C32234F6n();
        c32234F6n.setArguments(bundleA0G);
        A3H(c32234F6n, false);
    }
}
