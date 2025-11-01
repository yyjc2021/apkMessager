package com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.upsell.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC93734aB;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C23089Awv;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27627Cyt;
import p000X.C29677DwW;
import p000X.C29688Dwh;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class StorageSettingsEbUpsellFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C23089Awv A00;
    public C27627Cyt A01;
    public final C0K4 A02 = C29688Dwh.A00(C0RG.A0C, this, 30);

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        C29688Dwh c29688DwhA01 = C29688Dwh.A01(this, 29);
        C0K4 c0k4A00 = C29688Dwh.A00(C0RG.A0C, C29688Dwh.A01(this, 26), 27);
        this.A00 = (C23089Awv) AbstractC22358AkJ.A0w(C29688Dwh.A01(c0k4A00, 28), c29688DwhA01, C29677DwW.A00(c0k4A00, null, 28), AbstractC93734aB.A1G(C23089Awv.class));
        C27627Cyt c27627Cyt = (C27627Cyt) C272118f.A01(82305);
        this.A01 = c27627Cyt;
        if (c27627Cyt == null) {
            C24750yX.A0O("storageManagementSettingsLogger");
            throw C0RU.createAndThrow();
        }
        c27627Cyt.A00("STORAGE_SETTINGS_EB_SETUP_NUX_IMPRESSION");
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        C27627Cyt c27627Cyt = this.A01;
        if (c27627Cyt == null) {
            C24750yX.A0O("storageManagementSettingsLogger");
            throw C0RU.createAndThrow();
        }
        c27627Cyt.A00("STORAGE_SETTINGS_EB_SETUP_NUX_DISMISSED");
        return false;
    }
}
