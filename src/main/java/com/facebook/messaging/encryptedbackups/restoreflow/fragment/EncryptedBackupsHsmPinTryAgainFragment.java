package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.C18P;
import p000X.C26873Ckx;
import p000X.C273418w;
import p000X.CTM;
import p000X.Cw5;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EncryptedBackupsHsmPinTryAgainFragment extends EncryptedBackupsBaseFragment {
    public CTM A00;
    public Cw5 A01;
    public C26873Ckx A02;
    public final C273418w A03 = AbstractC22354AkF.A0E();

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = new Cw5(C18P.A0L(this), this);
        this.A02 = new C26873Ckx(this);
        FbUserSession fbUserSessionA02 = BaseFragment.A02(this, 82382);
        CTM ctm = new CTM();
        ctm.A00 = fbUserSessionA02;
        C273418w c273418wA0L = AbstractC22354AkF.A0L();
        ctm.A02 = c273418wA0L;
        ctm.A01 = AbstractC22354AkF.A0E();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = ctm;
        AbstractC22356AkH.A0T(c273418wA0L).A08("PIN_CODE_RESTORE_LOCKED_SCREEN");
    }
}
