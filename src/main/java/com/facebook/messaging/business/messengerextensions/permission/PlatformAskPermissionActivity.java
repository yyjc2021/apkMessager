package com.facebook.messaging.business.messengerextensions.permission;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22356AkH;
import p000X.AnonymousClass001;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C47754Mnd;

/* loaded from: classes9.dex */
public final class PlatformAskPermissionActivity extends FbFragmentActivity {
    public PlatformAskPermissionDialogFragment A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        PlatformAskPermissionDialogFragment platformAskPermissionDialogFragment = bundle != null ? (PlatformAskPermissionDialogFragment) BH4().A0Y(bundle, "ask_permission_dialog_fragment") : new PlatformAskPermissionDialogFragment();
        this.A00 = platformAskPermissionDialogFragment;
        if (platformAskPermissionDialogFragment != null) {
            platformAskPermissionDialogFragment.setArguments(AbstractC22356AkH.A0B(this));
        }
        PlatformAskPermissionDialogFragment platformAskPermissionDialogFragment2 = this.A00;
        if (platformAskPermissionDialogFragment2 != null) {
            platformAskPermissionDialogFragment2.A0u(false);
        }
        PlatformAskPermissionDialogFragment platformAskPermissionDialogFragment3 = this.A00;
        if (platformAskPermissionDialogFragment3 != null) {
            platformAskPermissionDialogFragment3.A0x(BH4(), "ask_permission_dialog_fragment");
        }
        PlatformAskPermissionDialogFragment platformAskPermissionDialogFragment4 = this.A00;
        if (platformAskPermissionDialogFragment4 != null) {
            platformAskPermissionDialogFragment4.A04 = new C47754Mnd(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        C0X0 c0x0BH4 = BH4();
        PlatformAskPermissionDialogFragment platformAskPermissionDialogFragment = this.A00;
        if (platformAskPermissionDialogFragment == null) {
            throw AnonymousClass001.A0O();
        }
        c0x0BH4.A0z(bundle, platformAskPermissionDialogFragment, "ask_permission_dialog_fragment");
    }
}
