package p000X;

import com.facebook.messaging.encryptedbackups.utils.debug.EncryptedBackupDebugActivity;

/* loaded from: classes6.dex */
public final class DdR implements Runnable {
    public static final String __redex_internal_original_name = "EncryptedBackupDebugActivity$continuePinSetupFlow$1";
    public final /* synthetic */ EncryptedBackupDebugActivity A00;

    public DdR(EncryptedBackupDebugActivity encryptedBackupDebugActivity) {
        this.A00 = encryptedBackupDebugActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EncryptedBackupDebugActivity encryptedBackupDebugActivity = this.A00;
        C27856DAm c27856DAm = encryptedBackupDebugActivity.A01;
        if (c27856DAm != null) {
            c27856DAm.A09("142857", null);
            C27856DAm c27856DAm2 = encryptedBackupDebugActivity.A01;
            if (c27856DAm2 != null) {
                c27856DAm2.A09("142857", null);
                return;
            }
        }
        C24750yX.A0O("pinViewData");
        throw C0RU.createAndThrow();
    }
}
