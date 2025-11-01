package p000X;

import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;

/* renamed from: X.04P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C04P implements IBinder.DeathRecipient {
    public static C04P A01;
    public final C0v3 A00;

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        C20430po c20430poA01 = this.A00.A01();
        synchronized (c20430poA01.A02) {
            c20430poA01.A01.A00.put(206, (byte) 49);
            C20430po.A02(c20430poA01);
        }
    }

    public C04P(C0v3 c0v3) throws RemoteException {
        this.A00 = c0v3;
        A00("activity");
        A00("SurfaceFlinger");
    }

    private void A00(String str) throws RemoteException {
        IBinder service = ServiceManager.getService(str);
        if (service != null) {
            try {
                service.linkToDeath(this, 0);
            } catch (RemoteException e) {
                C18960nH.A0H("SystemBinderDiedDetector", "linkToDeath failed", e);
                AbstractC23000uN.A00().C3q("SysBinderLinkToDeath", e, null);
            }
        }
    }
}
