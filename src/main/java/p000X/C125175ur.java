package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.5ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125175ur {
    public final AtomicReference A01 = new AtomicReference(C1FJ.A01);
    public C125185us A00 = new C125185us();

    public ListenableFuture A00(C4AA callable, Executor executor) {
        if (executor == null) {
            Preconditions.checkNotNull(executor);
            throw C0RU.createAndThrow();
        }
        final LA8 la8 = new LA8(LB2.NOT_RUN);
        la8.delegate = executor;
        la8.sequencer = this;
        LA9 la9 = new LA9(callable, la8, this);
        final SettableFuture settableFuture = new SettableFuture();
        final ListenableFuture listenableFuture = (ListenableFuture) this.A01.getAndSet(settableFuture);
        final RunnableFutureC475227d runnableFutureC475227d = new RunnableFutureC475227d();
        runnableFutureC475227d.A00 = new C475427f(la9, runnableFutureC475227d);
        listenableFuture.addListener(runnableFutureC475227d, la8);
        final ListenableFuture listenableFutureA07 = C1E6.A07(runnableFutureC475227d);
        Runnable runnable = new Runnable() { // from class: X.LA7
            public static final String __redex_internal_original_name = "ExecutionSequencer$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                RunnableFutureC475227d runnableFutureC475227d2 = runnableFutureC475227d;
                SettableFuture settableFuture2 = settableFuture;
                ListenableFuture listenableFuture2 = listenableFuture;
                ListenableFuture listenableFuture3 = listenableFutureA07;
                LA8 la82 = la8;
                if (runnableFutureC475227d2.isDone()) {
                    settableFuture2.setFuture(listenableFuture2);
                } else if (listenableFuture3.isCancelled() && la82.compareAndSet(LB2.NOT_RUN, LB2.CANCELLED)) {
                    runnableFutureC475227d2.cancel(false);
                }
            }
        };
        C1E5 c1e5 = C1E5.A01;
        listenableFutureA07.addListener(runnable, c1e5);
        runnableFutureC475227d.addListener(runnable, c1e5);
        return listenableFutureA07;
    }

    public ListenableFuture A01(Callable callable, Executor executor) {
        if (executor != null) {
            return A00(new C190718yS(callable, this, 2), executor);
        }
        Preconditions.checkNotNull(executor);
        throw C0RU.createAndThrow();
    }
}
