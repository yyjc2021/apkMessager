package com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22358AkJ;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C29671DwQ;
import p000X.C77473il;
import p000X.C93784aG;
import p000X.EnumC25999CMt;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class EbEvergreenResetBackupFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C93784aG A00;
    public C77473il A01;
    public final C0K4 A02 = AnonymousClass016.A01(C29671DwQ.A00(this, 13));

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = AbstractC22358AkJ.A0d();
        this.A00 = AbstractC22358AkJ.A0l();
        AbstractC22353AkE.A0a(this).A04(EnumC25999CMt.A0L, C0RG.A01);
        AbstractC22353AkE.A0a(this).A08("RESTORE_AND_CREATE_BACKUP_UPSELL_NUX_SCREEN_IMPRESSION");
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        C77473il c77473il = this.A01;
        if (c77473il == null) {
            C24750yX.A0O("cooldownHelper");
            throw C0RU.createAndThrow();
        }
        c77473il.A00();
        return false;
    }
}
