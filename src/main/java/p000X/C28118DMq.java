package p000X;

import com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGDriveRestoreFragment;

/* renamed from: X.DMq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28118DMq implements EAB {
    public final /* synthetic */ GDriveSetupRestoreFragment A00;

    public C28118DMq(GDriveSetupRestoreFragment gDriveSetupRestoreFragment) {
        this.A00 = gDriveSetupRestoreFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    @Override // p000X.EAB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BvK() {
        String str;
        GDriveSetupRestoreFragment gDriveSetupRestoreFragment = this.A00;
        if (gDriveSetupRestoreFragment instanceof EncryptedBackupsGDriveRestoreFragment) {
            EncryptedBackupsGDriveRestoreFragment encryptedBackupsGDriveRestoreFragment = (EncryptedBackupsGDriveRestoreFragment) gDriveSetupRestoreFragment;
            DMR dmr = encryptedBackupsGDriveRestoreFragment.A0A;
            if (dmr != null) {
                encryptedBackupsGDriveRestoreFragment.A1a();
                dmr.A08("RESTORE_WITH_GDRIVE_SECONDARY_ACTION");
                C27850D9t c27850D9t = encryptedBackupsGDriveRestoreFragment.A0C;
                if (c27850D9t != null) {
                    CPZ cpzA02 = c27850D9t.A02((AbstractC26031CPa) encryptedBackupsGDriveRestoreFragment.A0G.getValue(), false);
                    if (cpzA02 instanceof C25676C3j) {
                        EncryptedBackupsGDriveRestoreFragment.A02(encryptedBackupsGDriveRestoreFragment, ((C25676C3j) cpzA02).A00.toString());
                        return;
                    }
                    if (!(cpzA02 instanceof C25677C3k)) {
                        throw C18N.A16();
                    }
                    DMR dmr2 = encryptedBackupsGDriveRestoreFragment.A0A;
                    if (dmr2 != null) {
                        encryptedBackupsGDriveRestoreFragment.A1a();
                        dmr2.A08("RESTORE_OPEN_HELP_CENTER");
                        GTB gtb = ((GDriveSetupRestoreFragment) encryptedBackupsGDriveRestoreFragment).A03;
                        if (gtb != null) {
                            gtb.A0B(encryptedBackupsGDriveRestoreFragment.requireContext(), ((C25677C3k) cpzA02).A00, encryptedBackupsGDriveRestoreFragment.A1a());
                            return;
                        }
                        str = "messengerBrowserLauncher";
                    } else {
                        str = "restoreFlowLogger";
                    }
                } else {
                    str = "restoreBtnUtils";
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.EAB
    public void BvQ() {
        this.A00.A1i(true);
    }

    @Override // p000X.EAB
    public void CcD() {
        AbstractC22353AkE.A1A(this.A00);
    }
}
