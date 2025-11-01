package p000X;

import android.os.IBinder;

/* loaded from: classes9.dex */
public final class NRV implements IBinder.DeathRecipient {
    public final /* synthetic */ InterfaceC09350Kg A00;

    public NRV(InterfaceC09350Kg interfaceC09350Kg) {
        this.A00 = interfaceC09350Kg;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.A00.resumeWith(C0AX.A00(AnonymousClass001.A0T("Binder died")));
    }
}
