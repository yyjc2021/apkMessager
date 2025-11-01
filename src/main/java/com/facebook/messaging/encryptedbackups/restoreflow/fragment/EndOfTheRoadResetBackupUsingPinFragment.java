package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C23076Awh;
import p000X.C29677DwW;
import p000X.C29690Dwj;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class EndOfTheRoadResetBackupUsingPinFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C23076Awh A00;
    public final C0K4 A01 = AnonymousClass016.A01(C29690Dwj.A01(this, 22));

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        C29677DwW c29677DwWA00 = C29677DwW.A00(this, A1b(), 46);
        C0K4 c0k4A00 = C29690Dwj.A00(C0RG.A0C, C29690Dwj.A01(this, 23), 24);
        this.A00 = (C23076Awh) AbstractC22358AkJ.A0w(C29690Dwj.A01(c0k4A00, 25), c29677DwWA00, C29677DwW.A00(c0k4A00, null, 45), AbstractC93734aB.A1G(C23076Awh.class));
        AbstractC22353AkE.A0a(this).A08("RESTORE_AND_CREATE_BACKUP_UPSELL_NUX_SCREEN_IMPRESSION");
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        return false;
    }
}
