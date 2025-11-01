package p000X;

import java.util.concurrent.ScheduledFuture;

/* loaded from: classes8.dex */
public final class KSI implements Runnable {
    public static final String __redex_internal_original_name = "MediaSyncSeekRateLimiter$runnable$1";
    public final /* synthetic */ JXC A00;

    public KSI(JXC jxc) {
        this.A00 = jxc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScheduledFuture scheduledFuture;
        JXC jxc = this.A00;
        synchronized (jxc) {
            jxc.A07 = false;
            if (jxc.A00 < 0 || jxc.A01 < 0 || ((scheduledFuture = jxc.A06) != null && scheduledFuture.isCancelled())) {
                jxc.A06 = null;
            } else {
                JXC.A00(jxc, jxc.A00, C18P.A0E(jxc.A02) - jxc.A01);
            }
            jxc.A00 = -1;
            jxc.A01 = -1L;
        }
    }
}
