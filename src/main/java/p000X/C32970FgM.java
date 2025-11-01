package p000X;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.FgM */
/* loaded from: classes7.dex */
public final class C32970FgM {
    public long A00;
    public Future A01;
    public ScheduledExecutorService A02;

    public synchronized void A00() {
        this.A00 = 0L;
        Future future = this.A01;
        if (future != null) {
            future.cancel(false);
        }
        this.A01 = null;
    }

    public synchronized void A01(Runnable runnable) {
        if (this.A01 == null) {
            long j = this.A00;
            long j2 = j == 0 ? 600000L : j * 2;
            this.A00 = j2;
            this.A01 = this.A02.schedule(new RunnableC36053HCv(this, runnable), j2, TimeUnit.MILLISECONDS);
        }
    }
}
