package com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment;

import android.os.Bundle;
import android.view.View;
import p000X.AbstractC22359AkK;
import p000X.C24750yX;
import p000X.C29966E3h;
import p000X.DGL;
import p000X.DMO;
import p000X.NL1;

/* loaded from: classes6.dex */
public class HsmDeleteAndResetPinFragment extends HsmPinCodeSetupFragment {
    public NL1 A00;

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        ((HsmPinCodeSetupBaseFragment) this).A02 = new DMO(this, 0);
        NL1 nl1A0b = AbstractC22359AkK.A0b();
        C24750yX.A0G(nl1A0b, 0);
        this.A00 = nl1A0b;
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        DGL.A00(this, AbstractC22359AkK.A0F(A1p().A0J), C29966E3h.A00(this, 6), 56);
    }
}
