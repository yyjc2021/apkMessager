package com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment;

import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupFragment;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.Cw6;

/* loaded from: classes6.dex */
public final class Web2MobileOnboardingPinSetupFragment extends HsmPinCodeSetupFragment {
    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment
    public void A1w() {
        Cw6 cw6 = ((HsmPinCodeSetupBaseFragment) this).A07;
        if (cw6 == null) {
            C24750yX.A0O("secureAuthListener");
            throw C0RU.createAndThrow();
        }
        cw6.A00();
        A20();
        A1s();
    }
}
