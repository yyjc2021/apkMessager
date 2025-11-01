package p000X;

import android.os.SystemClock;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.RdE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class ScheduledFutureC55242RdE extends FutureTask implements ScheduledFuture {
    public final long A00;
    public final C54389R3o A01;

    public ScheduledFutureC55242RdE(Callable callable, long j) {
        super(callable);
        C54389R3o c54389R3o = new C54389R3o();
        c54389R3o.A02 = true;
        C1N8.A00(c54389R3o, this);
        c54389R3o.A02 = true;
        this.A01 = c54389R3o;
        this.A00 = j + SystemClock.elapsedRealtime();
    }

    public final void A00() {
        super.runAndReset();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        this.A01.A00();
        return super.cancel(z);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        Delayed delayed2 = delayed;
        C24750yX.A0G(delayed2, 0);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return C24750yX.A01(getDelay(timeUnit), delayed2.getDelay(timeUnit));
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        Throwable th;
        C54389R3o c54389R3o = this.A01;
        synchronized (c54389R3o) {
            if (!isCancelled() && isDone()) {
                boolean z = c54389R3o.A01;
                try {
                    get();
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        c54389R3o.A00 = cause;
                    } else {
                        c54389R3o.A00 = e;
                    }
                } catch (Exception unused) {
                }
                if (!c54389R3o.A02 && (th = c54389R3o.A00) != null) {
                    throw AnonymousClass001.A0U(th);
                }
                c54389R3o.A01 = z;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        C24750yX.A0G(timeUnit, 1);
        this.A01.A00();
        return super.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        C24750yX.A0G(timeUnit, 0);
        return timeUnit.convert(this.A00 - SystemClock.elapsedRealtime(), TimeUnit.MILLISECONDS);
    }

    public ScheduledFutureC55242RdE(Object obj, Runnable runnable, long j) {
        super(runnable, obj);
        C54389R3o c54389R3o = new C54389R3o();
        c54389R3o.A02 = true;
        C1N8.A00(c54389R3o, this);
        c54389R3o.A02 = true;
        this.A01 = c54389R3o;
        this.A00 = j + SystemClock.elapsedRealtime();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public Object get() {
        this.A01.A00();
        return super.get();
    }
}
