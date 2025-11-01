package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EncryptedBackupsNuxViewData;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C22465Am5;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.EnumC25999CMt;
import p000X.EnumC26000CMu;
import p000X.GTB;
import p000X.InterfaceC50462OTv;
import p000X.NL1;

/* loaded from: classes6.dex */
public final class EncryptedBackupsHsmPinCodeRestoreFragment extends HsmPinCodeRestoreFragment implements InterfaceC50462OTv {
    public GTB A00;
    public C22465Am5 A01;
    public NL1 A02;
    public EncryptedBackupsNuxViewData A03;

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        EncryptedBackupsNuxViewData encryptedBackupsNuxViewData = new EncryptedBackupsNuxViewData(BaseFragment.A02(this, 82377), requireContext());
        this.A03 = encryptedBackupsNuxViewData;
        AbstractC22353AkE.A1C(AbstractC22357AkI.A0G(encryptedBackupsNuxViewData.A09), encryptedBackupsNuxViewData.A04, false);
        this.A02 = AbstractC22359AkK.A0b();
        GTB gtbA0W = AbstractC22359AkK.A0W();
        C24750yX.A0G(gtbA0W, 0);
        this.A00 = gtbA0W;
        this.A01 = (C22465Am5) C272118f.A01(82226);
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment
    public void A1p() {
        Intent intentPutExtra;
        String str;
        EncryptedBackupsNuxViewData encryptedBackupsNuxViewData = this.A03;
        if (encryptedBackupsNuxViewData != null) {
            AbstractC22361AkM.A1C(encryptedBackupsNuxViewData.A06, A1n() ? EnumC25999CMt.A0L : EnumC25999CMt.A0Y);
            if (A1n()) {
                A1i();
                if (this.A02 == null) {
                    str = "intentBuilder";
                } else {
                    intentPutExtra = NL1.A00(A1a(), A1b(), this, "hsm_restore_success");
                    if (intentPutExtra == null) {
                        return;
                    }
                }
            } else {
                intentPutExtra = AnonymousClass001.A08("hsm_restore_success").putExtra("bundle_extras", A1a());
            }
            A1Y(intentPutExtra);
            return;
        }
        str = "nuxViewData";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment
    public void A1q() {
        if (!A1n()) {
            super.A1q();
            return;
        }
        A1i();
        if (this.A02 == null) {
            C24750yX.A0O("intentBuilder");
            throw C0RU.createAndThrow();
        }
        Intent intentA00 = NL1.A00(A1a(), A1b(), this, EnumC26000CMu.A0Q.key);
        if (intentA00 != null) {
            A1Y(intentA00);
        }
    }
}
