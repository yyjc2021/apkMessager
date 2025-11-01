package p000X;

import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsSetupFragment;

/* renamed from: X.CvD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27444CvD {
    public final /* synthetic */ EncryptedBackupsSetupFragment A00;

    public C27444CvD(EncryptedBackupsSetupFragment encryptedBackupsSetupFragment) {
        this.A00 = encryptedBackupsSetupFragment;
    }

    public void A00() {
        EncryptedBackupsSetupFragment encryptedBackupsSetupFragment = this.A00;
        if (encryptedBackupsSetupFragment.A1e().A0O(encryptedBackupsSetupFragment.A1b())) {
            AbstractC22352AkD.A1M(EnumC26000CMu.A06, encryptedBackupsSetupFragment);
            encryptedBackupsSetupFragment.A1d().A07("SETUP_INTRO_SCREEN_CANCEL_TAP");
        } else {
            encryptedBackupsSetupFragment.A1d().A09("SETUP_INTRO_SCREEN_CANCEL_TAP");
            EncryptedBackupsSetupFragment.A09(encryptedBackupsSetupFragment);
        }
    }
}
