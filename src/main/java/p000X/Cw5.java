package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinTryAgainFragment;

/* loaded from: classes6.dex */
public final class Cw5 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EncryptedBackupsHsmPinTryAgainFragment A01;

    public Cw5(FbUserSession fbUserSession, EncryptedBackupsHsmPinTryAgainFragment encryptedBackupsHsmPinTryAgainFragment) {
        this.A01 = encryptedBackupsHsmPinTryAgainFragment;
        this.A00 = fbUserSession;
    }

    public void A00() {
        EncryptedBackupsHsmPinTryAgainFragment encryptedBackupsHsmPinTryAgainFragment = this.A01;
        CTM ctm = encryptedBackupsHsmPinTryAgainFragment.A00;
        if (ctm == null) {
            C24750yX.A0O("hsmPinTryAgainViewData");
            throw C0RU.createAndThrow();
        }
        AbstractC22356AkH.A0T(ctm.A02).A02(ctm.A00, "PIN_CODE_RESTORE_LOCKED_SKIP_CLICK");
        AbstractC22352AkD.A1M(EnumC26000CMu.A07, encryptedBackupsHsmPinTryAgainFragment);
    }
}
