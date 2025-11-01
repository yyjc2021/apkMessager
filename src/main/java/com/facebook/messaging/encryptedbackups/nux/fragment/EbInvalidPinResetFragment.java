package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC93744aC;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C26837CkM;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27634Cz1;

/* loaded from: classes6.dex */
public final class EbInvalidPinResetFragment extends EbNuxPinSetupFragment {
    public C26837CkM A00;

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment, com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = (C26837CkM) C272118f.A01(82216);
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment
    public void A1r() {
    }

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment, com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment
    public void A1w() {
        super.A1w();
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C26837CkM c26837CkM = this.A00;
        if (c26837CkM == null) {
            C24750yX.A0O("invalidPinResetPinViewData");
            throw C0RU.createAndThrow();
        }
        C24750yX.A0G(fbUserSessionA0L, 0);
        C27634Cz1 c27634Cz1 = (C27634Cz1) C273418w.A0D(c26837CkM.A00);
        Long l = c27634Cz1.A00;
        if (l != null) {
            AbstractC93744aC.A0O(c27634Cz1.A01).flowEndSuccess(l.longValue());
        }
    }
}
