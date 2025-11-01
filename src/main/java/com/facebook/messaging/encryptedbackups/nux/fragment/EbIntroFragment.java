package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EncryptedBackupsNuxViewData;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AnonymousClass016;
import p000X.C02M;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C22F;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27546Cx8;
import p000X.C29671DwQ;
import p000X.CLT;
import p000X.EnumC26000CMu;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class EbIntroFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C22F A00;
    public C27546Cx8 A01;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, C29671DwQ.A00(this, 29));

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        C02M.A00(1148587928);
        A1q().A02();
    }

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        super.A1S(bundle);
        this.A00 = (C22F) AbstractC272018e.A05(67914);
        this.A01 = (C27546Cx8) C272118f.A01(82227);
        C22F c22f = this.A00;
        if (c22f == null) {
            str = "nuxFlagManager";
        } else {
            int iA08 = c22f.A08();
            C27546Cx8 c27546Cx8 = this.A01;
            if (c27546Cx8 != null) {
                CLT cltA00 = c27546Cx8.A00(A1b());
                EncryptedBackupsNuxViewData encryptedBackupsNuxViewDataA1q = A1q();
                Integer numValueOf = Integer.valueOf(iA08);
                C0M4 c0m4 = encryptedBackupsNuxViewDataA1q.A0B.A00;
                AbstractC22353AkE.A0b(c0m4).A04(encryptedBackupsNuxViewDataA1q.A03, cltA00, numValueOf);
                AbstractC22353AkE.A0b(c0m4).A09("SETUP_EDUCATIONAL_SCREEN_IMPRESSION");
                AbstractC22353AkE.A0b(c0m4).A0A("EbIntroFragment");
                return;
            }
            str = "touchPointProvider";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        AbstractC22357AkI.A0T(A1q().A0B).A07("SETUP_EDUCATIONAL_SCREEN_BACK_BUTTON_TAP");
        AbstractC22352AkD.A1M(EnumC26000CMu.A0X, this);
        return true;
    }
}
