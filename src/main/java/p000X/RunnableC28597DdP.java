package p000X;

import com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment;

/* renamed from: X.DdP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28597DdP implements Runnable {
    public static final String __redex_internal_original_name = "GDriveSetupRestoreFragment$handleGooglePlayServicesUnrecoverableError$1";
    public final /* synthetic */ GDriveSetupRestoreFragment A00;

    public RunnableC28597DdP(GDriveSetupRestoreFragment gDriveSetupRestoreFragment) {
        this.A00 = gDriveSetupRestoreFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GDriveSetupRestoreFragment gDriveSetupRestoreFragment = this.A00;
        C0M4 c0m4 = gDriveSetupRestoreFragment.A01;
        if (c0m4 == null) {
            C24750yX.A0O("toaster");
            throw C0RU.createAndThrow();
        }
        AbstractC165617oR.A1T((C133746Pz) c0m4.get(), 2132023070);
        GDriveSetupRestoreFragment.A01(gDriveSetupRestoreFragment);
    }
}
