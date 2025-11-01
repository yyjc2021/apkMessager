package p000X;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes9.dex */
public final /* synthetic */ class NRS implements IBinder.DeathRecipient {
    public /* synthetic */ NG8 A00;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        NG8 ng8 = this.A00;
        C48644NEd c48644NEd = ng8.A05;
        c48644NEd.A01("reportBinderDeath", C18N.A1Z());
        ng8.A08.get();
        c48644NEd.A01("%s : Binder has died.", "AppUpdateService");
        List<O9K> list = ng8.A09;
        for (O9K o9k : list) {
            RemoteException remoteExceptionA08 = AbstractC44813L6s.A08("AppUpdateService");
            AnonymousClass415 anonymousClass415 = o9k.A00;
            if (anonymousClass415 != null) {
                anonymousClass415.A04(remoteExceptionA08);
            }
        }
        list.clear();
        synchronized (ng8.A07) {
            NG8.A00(ng8);
        }
    }
}
