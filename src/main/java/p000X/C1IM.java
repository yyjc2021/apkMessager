package p000X;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1IM */
/* loaded from: classes2.dex */
public final class C1IM implements C0K3 {
    public final C0M4 A00;
    public final ScheduledExecutorService A01;

    public C1IM(C0M4 c0m4, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(scheduledExecutorService, 2);
        this.A00 = c0m4;
        this.A01 = scheduledExecutorService;
    }

    @Override // p000X.C0K3
    public void Ctw(Runnable runnable, TimeUnit timeUnit) {
        C24750yX.A0G(timeUnit, 2);
        this.A01.schedule(runnable, 3L, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        ((Executor) this.A00.get()).execute(runnable);
    }
}
