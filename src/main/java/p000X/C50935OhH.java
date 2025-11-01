package p000X;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.OhH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50935OhH {
    public final ScheduledExecutorService A00;

    public C50935OhH(ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(scheduledExecutorService, 1);
        this.A00 = scheduledExecutorService;
    }

    public void A00(Runnable runnable, long j) {
        C24750yX.A0G(runnable, 1);
        this.A00.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }
}
