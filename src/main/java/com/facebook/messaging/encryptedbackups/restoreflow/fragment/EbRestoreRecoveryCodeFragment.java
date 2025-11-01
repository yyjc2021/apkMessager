package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C26142CTt;
import p000X.C27135CpR;
import p000X.C273518x;
import p000X.C28109DMf;
import p000X.C29690Dwj;
import p000X.C41681s6;
import p000X.C57162hE;
import p000X.DGL;
import p000X.E3Y;
import p000X.E9S;
import p000X.EnumC25999CMt;
import p000X.GTB;
import p000X.InterfaceC50462OTv;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbRestoreRecoveryCodeFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C41681s6 A00;
    public GTB A01;
    public E9S A02;
    public C27135CpR A03;
    public C26142CTt A04;
    public final C0K4 A06 = C29690Dwj.A00(C0RG.A0C, this, 5);
    public final C57162hE A05 = AbstractC22352AkD.A0Q();

    public static final void A08(EbRestoreRecoveryCodeFragment ebRestoreRecoveryCodeFragment) {
        C26142CTt c26142CTt = ebRestoreRecoveryCodeFragment.A04;
        if (c26142CTt != null) {
            AbstractC22356AkH.A0T(c26142CTt.A02).A08("RESTORE_WITH_RC_NOT_NOW");
            C26142CTt c26142CTt2 = ebRestoreRecoveryCodeFragment.A04;
            if (c26142CTt2 != null) {
                AbstractC22356AkH.A0T(c26142CTt2.A02).A08("RESTORE_SKIP_CONFIRMATION_ALERT_SHOW");
                ebRestoreRecoveryCodeFragment.A1m(C29690Dwj.A01(ebRestoreRecoveryCodeFragment, 3), C29690Dwj.A01(ebRestoreRecoveryCodeFragment, 4), 2132031743, 2132031741, 2132022134, 2132031742);
                return;
            }
        }
        C24750yX.A0O("viewData");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = AbstractC22359AkK.A0W();
        this.A02 = new C28109DMf(this);
        this.A03 = new C27135CpR(C18P.A0L(this), this);
        FbUserSession fbUserSessionA02 = BaseFragment.A02(this, 164181);
        C26142CTt c26142CTt = new C26142CTt();
        c26142CTt.A00 = fbUserSessionA02;
        c26142CTt.A02 = AbstractC22354AkF.A0L();
        c26142CTt.A03 = C273518x.A00(82226);
        c26142CTt.A01 = AbstractC22354AkF.A0E();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c26142CTt;
        this.A00 = AbstractC22357AkI.A0I(this);
        C26142CTt c26142CTt2 = this.A04;
        if (c26142CTt2 == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        EnumC25999CMt enumC25999CMtA1p = A1p();
        C24750yX.A0G(enumC25999CMtA1p, 0);
        if (enumC25999CMtA1p.equals(EnumC25999CMt.A0Y)) {
            AbstractC22356AkH.A0T(c26142CTt2.A02).A04(enumC25999CMtA1p, C0RG.A01);
        }
        AbstractC22356AkH.A0T(c26142CTt2.A02).A08("RESTORE_ENTER_RECOVERY_CODE_SCREEN_IMPRESSION");
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        if (this.mFragmentManager.A0T() > 0 || !A1n()) {
            return false;
        }
        A08(this);
        return true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putString("recovery_code", A1q().A01);
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        DGL.A00(this, A1q().A04, E3Y.A00(this, 35), 75);
        DGL.A00(this, A1q().A05, E3Y.A00(this, 36), 75);
        DGL.A00(this, A1q().A02, E3Y.A00(this, 37), 75);
        if (bundle == null || (string = bundle.getString("recovery_code")) == null) {
            return;
        }
        A1q().A01 = string;
    }
}
