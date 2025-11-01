package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import p000X.AbstractC22355AkG;
import p000X.C22448Alo;
import p000X.C24750yX;
import p000X.DMO;

/* loaded from: classes6.dex */
public final class AutoEbNuxPinSetupFragment extends EbNuxPinSetupFragment {
    public boolean A00;

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment, com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        Bundle bundle2;
        super.A1S(bundle);
        Bundle bundle3 = this.mArguments;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("com.facebook.fragment.BUNDLE_EXTRAS")) != null) {
            this.A00 = bundle2.getBoolean("SHOULD_SHOW_MORE_OPTIONS", false);
        }
        ((HsmPinCodeSetupBaseFragment) this).A02 = new DMO(this, 3);
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C22448Alo.A02(this, AbstractC22355AkG.A0E(this), 9);
    }
}
