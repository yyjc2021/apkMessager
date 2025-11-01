package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.4S2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4S2 extends AbstractC39338InL implements InterfaceScheduledFutureC90124Ik {
    public final ScheduledFuture A00;

    public C4S2(ListenableFuture listenableDelegate, ScheduledFuture scheduledDelegate) {
        super.A00 = listenableDelegate;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = scheduledDelegate;
    }

    @Override // p000X.C45Z, java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        boolean zCancel = super.cancel(mayInterruptIfRunning);
        if (zCancel) {
            this.A00.cancel(mayInterruptIfRunning);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Delayed other) {
        return this.A00.compareTo(other);
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit unit) {
        return this.A00.getDelay(unit);
    }
}
