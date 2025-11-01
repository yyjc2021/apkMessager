package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C26870Cku;
import p000X.C26871Ckv;
import p000X.C27279Crs;
import p000X.GTB;

/* loaded from: classes6.dex */
public final class EncryptedBackupsHsmPinDisabledFragment extends EncryptedBackupsBaseFragment {
    public GTB A00;
    public C27279Crs A01;
    public C26870Cku A02;
    public C26871Ckv A03;

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        C27279Crs c27279Crs = (C27279Crs) AbstractC272018e.A05(82380);
        this.A01 = c27279Crs;
        if (c27279Crs == null) {
            C24750yX.A0O("hsmPinDisabledViewData");
            throw C0RU.createAndThrow();
        }
        AbstractC22356AkH.A0T(c27279Crs.A02).A08("PIN_CODE_RESTORE_BLOCKED_SCREEN");
        this.A00 = AbstractC22359AkK.A0W();
        this.A03 = new C26871Ckv(this);
        this.A02 = new C26870Cku(this);
    }
}
