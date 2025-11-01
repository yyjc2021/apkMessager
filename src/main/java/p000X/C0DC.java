package p000X;

import android.os.IBinder;
import android.os.RemoteException;

/* renamed from: X.0DC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0DC implements IBinder.DeathRecipient {
    public IBinder A00;
    public IBinder A01;
    public String A02;
    public final /* synthetic */ C04R A03;

    public C0DC(IBinder iBinder, IBinder iBinder2, C04R c04r, String str) throws RemoteException {
        this.A03 = c04r;
        this.A02 = str;
        this.A01 = iBinder;
        this.A00 = iBinder2;
        try {
            iBinder2.linkToDeath(this, 0);
        } catch (RemoteException e) {
            AbstractC23000uN.A00().C3q("ContentProviderRecord", e, null);
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        C04R c04r = this.A03;
        c04r.A01.A01().A0C(System.currentTimeMillis(), this.A02, true);
        c04r.A02.remove(this.A01);
    }
}
