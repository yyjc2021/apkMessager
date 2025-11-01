package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.D0U;
import p000X.EnumC26000CMu;
import p000X.InterfaceC50462OTv;
import p000X.NL1;

/* loaded from: classes6.dex */
public final class EbPinCodeFreshlyCreatedRestoreFragment extends HsmPinCodeRestoreFragment implements InterfaceC50462OTv {
    public NL1 A00;
    public D0U A01;

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = (D0U) AbstractC272018e.A05(69401);
        this.A00 = AbstractC22359AkK.A0b();
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment
    public void A1p() {
        if (this.A01 == null) {
            C24750yX.A0O("deepLinkLauncher");
            throw C0RU.createAndThrow();
        }
        A1b();
        D0U.A00(requireContext(), "fb-messenger-secure://encrypted_backup");
        super.A1p();
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment
    public void A1q() {
        if (!A1n()) {
            super.A1q();
            return;
        }
        if (this.A00 == null) {
            C24750yX.A0O("intentBuilder");
            throw C0RU.createAndThrow();
        }
        Intent intentA00 = NL1.A00(A1a(), A1b(), this, EnumC26000CMu.A0Q.key);
        if (intentA00 != null) {
            A1Y(intentA00);
        }
    }
}
