package p000X;

import androidx.profileinstaller.ProfileInstallReceiver;

/* renamed from: X.Ncz */
/* loaded from: classes9.dex */
public final class C48903Ncz implements InterfaceC12290Yc {
    public final /* synthetic */ ProfileInstallReceiver A00;

    public C48903Ncz(ProfileInstallReceiver profileInstallReceiver) {
        this.A00 = profileInstallReceiver;
    }

    @Override // p000X.InterfaceC12290Yc
    public void CQX(int i, Object obj) {
        AbstractC08990Hv.A01.CQX(i, obj);
        this.A00.setResultCode(i);
    }
}
