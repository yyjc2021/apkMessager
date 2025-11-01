package p000X;

import androidx.work.multiprocess.RemoteWorkManagerClient;

/* renamed from: X.O6y */
/* loaded from: classes9.dex */
public final class RunnableC49978O6y implements Runnable {
    public static final String __redex_internal_original_name = "RemoteWorkManagerClient$SessionTracker";
    public RemoteWorkManagerClient A00;

    static {
        C101804pE.A00("SessionHandler");
    }

    @Override // java.lang.Runnable
    public void run() {
        RemoteWorkManagerClient remoteWorkManagerClient = this.A00;
        long j = remoteWorkManagerClient.A08;
        synchronized (remoteWorkManagerClient.A06) {
            long j2 = remoteWorkManagerClient.A08;
            NR9 nr9 = remoteWorkManagerClient.A00;
            if (nr9 != null) {
                if (j == j2) {
                    C101804pE.A01();
                    remoteWorkManagerClient.A02.unbindService(nr9);
                    C101804pE.A01();
                    AbstractC44814L6t.A1A(nr9.A00, "Binding died");
                    nr9.A01.A02();
                } else {
                    C101804pE.A01();
                }
            }
        }
    }
}
