package p000X;

import com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob;

/* renamed from: X.HBb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36007HBb implements Runnable {
    public static final String __redex_internal_original_name = "ScreenTimeAppJob$onVoipCallStateChanged$1";
    public final /* synthetic */ M4AScreenTimeSyncAppJob A00;
    public final /* synthetic */ boolean A01;

    public RunnableC36007HBb(M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob, boolean z) {
        this.A00 = m4AScreenTimeSyncAppJob;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob = this.A00;
        boolean z = this.A01;
        C95444dW c95444dWA04 = m4AScreenTimeSyncAppJob.A04();
        if (c95444dWA04 != null) {
            M4AScreenTimeSyncAppJob.A03(c95444dWA04, false, true);
            m4AScreenTimeSyncAppJob.A07(c95444dWA04, z ? "VOIP_START" : "VOIP_END");
        }
    }
}
