package p000X;

import com.facebook.messaging.encryptedbackups.autobackup.setup.AutoBackupSetupManager;

/* loaded from: classes6.dex */
public final class DHZ implements C48Y {
    public final /* synthetic */ C22I A00;
    public final /* synthetic */ AutoBackupSetupManager A01;

    public DHZ(C22I c22i, AutoBackupSetupManager autoBackupSetupManager) {
        this.A01 = autoBackupSetupManager;
        this.A00 = c22i;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        CP8 cp8 = (CP8) obj;
        boolean z = cp8 instanceof C93844aN;
        Boolean boolA0g = C18N.A0g();
        if (z) {
            Object obj2 = ((C93844aN) cp8).A00;
            if (((CharSequence) obj2).length() > 0 && this.A01.A03.A00((String) obj2) != null) {
                this.A00.A05(AnonymousClass001.A0K());
                return;
            }
        }
        this.A00.A05(boolA0g);
    }
}
