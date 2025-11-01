package com.facebook.messaging.encryptedbackups.networkverification.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C29688Dwh;

/* loaded from: classes6.dex */
public final class NetworkVerificationAskQRCodeFragment extends EncryptedBackupsBaseFragment {
    public String A00;
    public final C0K4 A01 = C29688Dwh.A00(C0RG.A0C, this, 40);

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        Bundle bundle2 = this.mArguments;
        this.A00 = bundle2 != null ? bundle2.getString("entrypoint") : null;
    }
}
