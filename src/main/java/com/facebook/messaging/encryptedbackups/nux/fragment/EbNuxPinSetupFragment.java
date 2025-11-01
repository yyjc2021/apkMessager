package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupFragment;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C27349Ct9;
import p000X.C29966E3h;
import p000X.CJT;
import p000X.DGL;
import p000X.NL1;

/* loaded from: classes6.dex */
public class EbNuxPinSetupFragment extends HsmPinCodeSetupFragment {
    public C27349Ct9 A00;
    public NL1 A01;

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        NL1 nl1A0b = AbstractC22359AkK.A0b();
        C24750yX.A0G(nl1A0b, 0);
        this.A01 = nl1A0b;
        C27349Ct9 c27349Ct9 = (C27349Ct9) AbstractC272018e.A05(82373);
        this.A00 = c27349Ct9;
        if (c27349Ct9 != null) {
            DGL.A00(this, c27349Ct9.A02, C29966E3h.A00(this, 31), 65);
            C27349Ct9 c27349Ct92 = this.A00;
            if (c27349Ct92 != null) {
                DGL.A00(this, c27349Ct92.A01, C29966E3h.A00(this, 32), 65);
                return;
            }
        }
        C24750yX.A0O("nuxPinSetupViewData");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment
    public void A1w() {
        C27349Ct9 c27349Ct9 = this.A00;
        if (c27349Ct9 == null) {
            C24750yX.A0O("nuxPinSetupViewData");
            throw C0RU.createAndThrow();
        }
        AbstractC22357AkI.A0G(c27349Ct9.A04).A01(c27349Ct9.A02, CJT.A04);
    }
}
