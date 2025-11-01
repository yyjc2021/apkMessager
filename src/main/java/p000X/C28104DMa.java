package p000X;

import com.facebook.messaging.encryptedbackups.nux.fragment.GDriveIntroFragment;

/* renamed from: X.DMa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28104DMa implements E9Q {
    public final /* synthetic */ GDriveIntroFragment A00;

    public C28104DMa(GDriveIntroFragment gDriveIntroFragment) {
        this.A00 = gDriveIntroFragment;
    }

    @Override // p000X.E9Q
    public void CG2() {
        GDriveIntroFragment gDriveIntroFragment = this.A00;
        gDriveIntroFragment.A1d().A09("SETUP_EDUCATIONAL_SCREEN_GO_TO_GDRIVE_SETUP_TAP");
        AbstractC22352AkD.A1M(EnumC26000CMu.A0k, gDriveIntroFragment);
    }

    @Override // p000X.E9Q
    public void CUl() {
        GDriveIntroFragment gDriveIntroFragment = this.A00;
        gDriveIntroFragment.A1d().A07("SETUP_EDUCATIONAL_SCREEN_CANCEL_TAP");
        AbstractC22352AkD.A1M(EnumC26000CMu.A0X, gDriveIntroFragment);
    }
}
