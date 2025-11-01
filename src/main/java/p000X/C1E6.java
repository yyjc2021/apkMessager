package p000X;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1E6 */
/* loaded from: classes2.dex */
public abstract class C1E6 {
    public static C2XC A00(Iterable futures) {
        C28161Cw c28161Cw = AbstractC63222tY.A03;
        return new C2XC(ImmutableList.copyOf(futures), true);
    }

    public static C2XC A01(Iterable futures) {
        C28161Cw c28161Cw = AbstractC63222tY.A03;
        return new C2XC(ImmutableList.copyOf(futures), false);
    }

    public static C2XC A02(ListenableFuture... futures) {
        C28161Cw c28161Cw = AbstractC63222tY.A03;
        return new C2XC(ImmutableList.copyOf(futures), true);
    }

    public static C2XC A03(ListenableFuture... futures) {
        C28161Cw c28161Cw = AbstractC63222tY.A03;
        return new C2XC(ImmutableList.copyOf(futures), false);
    }

    public static C31041Qx A04(Iterable futures) {
        return new C31041Qx(ImmutableList.copyOf(futures), false);
    }

    public static C31041Qx A05(ListenableFuture... futures) {
        return new C31041Qx(ImmutableList.copyOf(futures), false);
    }

    @NeverInline
    public static C679237t A06() {
        C679237t c679237t = C679237t.A00;
        return c679237t == null ? new C679237t() : c679237t;
    }

    public static ListenableFuture A07(ListenableFuture future) {
        if (future.isDone()) {
            return future;
        }
        C46Q c46q = new C46Q();
        c46q.A00 = future;
        future.addListener(c46q, C1E5.A01);
        return c46q;
    }

    public static ListenableFuture A08(ListenableFuture delegate, ScheduledExecutorService time, TimeUnit unit, long scheduledExecutor) {
        if (delegate.isDone()) {
            return delegate;
        }
        C56V c56v = new C56V();
        c56v.A00 = delegate;
        C56W c56w = new C56W();
        c56w.A00 = c56v;
        c56v.A01 = time.schedule(c56w, scheduledExecutor, unit);
        delegate.addListener(c56w, C1E5.A01);
        return c56v;
    }

    public static ListenableFuture A09(Object value) {
        return value == null ? C1FJ.A01 : new C1FJ(value);
    }

    public static RunnableFutureC475227d A0A(C4AA callable, Executor executor) {
        RunnableFutureC475227d runnableFutureC475227d = new RunnableFutureC475227d();
        runnableFutureC475227d.A00 = new C475427f(callable, runnableFutureC475227d);
        executor.execute(runnableFutureC475227d);
        return runnableFutureC475227d;
    }

    public static Object A0B(Future future) {
        boolean zIsDone = future.isDone();
        if (zIsDone) {
            return C1FZ.A00(future);
        }
        Preconditions.checkState(zIsDone, "Future was expected to be done: %s", future);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static void A0C(C0M4 c0m4, C4LW c4lw, ListenableFuture listenableFuture) {
        A0E(c4lw, listenableFuture, (Executor) c0m4.get());
    }

    public static void A0D(C4LW c4lw, ListenableFuture listenableFuture) {
        A0E(c4lw, listenableFuture, C1E5.A01);
    }

    public static void A0E(final C4LW future, final ListenableFuture callback, Executor executor) {
        if (future != null) {
            callback.addListener(new Runnable(future, callback) { // from class: X.1E7
                public static final String __redex_internal_original_name = "Futures$CallbackListener";
                public final C4LW A00;
                public final Future A01;

                public C1E7(final C4LW future2, final Future callback2) {
                    this.A01 = callback2;
                    this.A00 = future2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    C4LW c4lw;
                    Future future2 = this.A01;
                    if (!(future2 instanceof AnonymousClass457) || (th = ((AnonymousClass457) future2).tryInternalFastPathGetFailure()) == null) {
                        try {
                            this.A00.onSuccess(C1E6.A0B(future2));
                            return;
                        } catch (ExecutionException e) {
                            c4lw = this.A00;
                            th = e.getCause();
                        } catch (Throwable th) {
                            th = th;
                            c4lw = this.A00;
                        }
                    } else {
                        c4lw = this.A00;
                    }
                    c4lw.onFailure(th);
                }

                public String toString() {
                    MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
                    stringHelper.addValue(this.A00);
                    return stringHelper.toString();
                }
            }, executor);
        } else {
            Preconditions.checkNotNull(future2);
            throw C0RU.createAndThrow();
        }
    }
}
