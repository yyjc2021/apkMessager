package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.C26875Ckz;
import p000X.C273418w;
import p000X.CSW;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EncryptedBackupsOtherStepsToRestoreFragment extends EncryptedBackupsBaseFragment {
    public CSW A00;
    public C26875Ckz A01;

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = new C26875Ckz(this);
        FbUserSession fbUserSessionA02 = BaseFragment.A02(this, 82383);
        CSW csw = new CSW();
        csw.A00 = fbUserSessionA02;
        C273418w c273418wA0L = AbstractC22354AkF.A0L();
        csw.A01 = c273418wA0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = csw;
        AbstractC22356AkH.A0T(c273418wA0L).A08("RESTORE_END_OF_ROAD_SCREEN_IMPRESSION");
    }
}
