package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.os.Bundle;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C29671DwQ;
import p000X.C29966E3h;
import p000X.Cr1;
import p000X.DGL;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class EbNewUserOnboardingOptOutSettingFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public Cr1 A00;
    public final C0K4 A01 = AnonymousClass016.A00(C0RG.A0C, C29671DwQ.A00(this, 33));

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        Cr1 cr1 = (Cr1) AbstractC272018e.A05(82372);
        C24750yX.A0G(cr1, 0);
        this.A00 = cr1;
        AbstractC22357AkI.A0T(cr1.A00).A09("NEW_USER_FLOW_SETTINGS_IMPRESSION");
        Cr1 cr12 = this.A00;
        if (cr12 != null) {
            DGL.A00(this, AbstractC22359AkK.A0F(cr12.A02), C29966E3h.A00(this, 30), 64);
        } else {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        A1d().A09("NEW_USER_FLOW_SETTINGS_DISMISS");
        return false;
    }
}
