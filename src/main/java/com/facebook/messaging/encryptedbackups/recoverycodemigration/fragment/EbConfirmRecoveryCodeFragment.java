package com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment;

import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EncryptedBackupsNuxViewData;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C22452Als;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28108DMe;
import p000X.C41681s6;
import p000X.C57162hE;
import p000X.DGL;
import p000X.DMU;
import p000X.E3Y;
import p000X.E9S;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class EbConfirmRecoveryCodeFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C41681s6 A00;
    public E9S A01;
    public final C57162hE A03 = AbstractC22352AkD.A0Q();
    public final C273418w A02 = C273518x.A00(82192);
    public final C0K4 A04 = AnonymousClass016.A00(C0RG.A0C, C22452Als.A00(this, 38));

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = AbstractC22357AkI.A0I(this);
        this.A01 = new C28108DMe(this);
        EncryptedBackupsNuxViewData encryptedBackupsNuxViewDataA1q = A1q();
        C0M4 c0m4 = this.A02.A00;
        DMU dmuA0b = AbstractC22353AkE.A0b(c0m4);
        C24750yX.A0G(dmuA0b, 0);
        encryptedBackupsNuxViewDataA1q.A00 = dmuA0b;
        AbstractC22353AkE.A0b(c0m4).A09("CONFIRM_SCREEN_IMPRESSION");
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        AbstractC22357AkI.A0T(this.A02).A09("BACK_BUTTON_TAP");
        return false;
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
        DGL.A00(this, A1q().A04, E3Y.A00(this, 25), 72);
        DGL.A00(this, A1q().A05, E3Y.A00(this, 26), 72);
        DGL.A00(this, A1q().A02, E3Y.A00(this, 27), 72);
        if (bundle == null || (string = bundle.getString("recovery_code")) == null) {
            return;
        }
        A1q().A01 = string;
    }
}
