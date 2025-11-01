package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1um */
/* loaded from: classes2.dex */
public final class C43051um extends AbstractC63392ts implements InterfaceC22154Age {
    public final Executor A00;

    public C43051um(Executor executor) {
        this.A00 = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // p000X.InterfaceC22154Age
    public InterfaceC76093eU BUw(Runnable runnable, InterfaceC09530Lf interfaceC09530Lf, long j) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.A00;
        if ((executor instanceof ScheduledExecutorService) && (scheduledExecutorService = (ScheduledExecutorService) executor) != null) {
            try {
                final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
                if (scheduledFutureSchedule != null) {
                    return new InterfaceC76093eU(scheduledFutureSchedule) { // from class: X.5U4
                        public final Future A00;

                        {
                            this.A00 = scheduledFutureSchedule;
                        }

                        @Override // p000X.InterfaceC76093eU
                        public void dispose() {
                            this.A00.cancel(false);
                        }

                        public String toString() {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("DisposableFutureHandle[");
                            sbA0k.append(this.A00);
                            return C18P.A0p(sbA0k);
                        }
                    };
                }
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                AbstractC42901uW.A03(cancellationException, interfaceC09530Lf);
            }
        }
        return RunnableC119325ju.A00.BUw(runnable, interfaceC09530Lf, j);
    }

    @Override // p000X.InterfaceC22154Age
    public void Cu4(InterfaceC89104Dm interfaceC89104Dm, long j) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.A00;
        if ((executor instanceof ScheduledExecutorService) && (scheduledExecutorService = (ScheduledExecutorService) executor) != null) {
            C5LC c5lc = new Runnable(interfaceC89104Dm, this) { // from class: X.5LC
                public static final String __redex_internal_original_name = "ResumeUndispatchedRunnable";
                public final InterfaceC89104Dm A00;
                public final AbstractC63382tr A01;

                public C5LC(InterfaceC89104Dm interfaceC89104Dm2, AbstractC63382tr this) {
                    this.A01 = this;
                    this.A00 = interfaceC89104Dm2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.A00.Csd(C0Es.A00, this.A01);
                }
            };
            InterfaceC09530Lf context = interfaceC89104Dm2.getContext();
            try {
                ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(c5lc, j, TimeUnit.MILLISECONDS);
                if (scheduledFutureSchedule != null) {
                    AbstractC43171uy.A01(new InterfaceC76783hN(scheduledFutureSchedule) { // from class: X.5LD
                        public final Future A00;

                        public C5LD(Future scheduledFutureSchedule2) {
                            this.A00 = scheduledFutureSchedule2;
                        }

                        @Override // p000X.InterfaceC76783hN
                        public void BUl(Throwable th) {
                            this.A00.cancel(false);
                        }

                        public String toString() {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("CancelFutureOnCancel[");
                            sbA0k.append(this.A00);
                            return C18P.A0p(sbA0k);
                        }
                    }, interfaceC89104Dm2);
                    return;
                }
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                AbstractC42901uW.A03(cancellationException, context);
            }
        }
        RunnableC119325ju.A00.Cu4(interfaceC89104Dm2, j);
    }

    @Override // p000X.AbstractC63382tr
    public void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        try {
            this.A00.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            AbstractC42901uW.A03(cancellationException, interfaceC09530Lf);
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            C8RU.A01.dispatch(interfaceC09530Lf, runnable);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C43051um) && ((C43051um) obj).A00 == this.A00;
    }

    public int hashCode() {
        return System.identityHashCode(this.A00);
    }

    @Override // p000X.AbstractC63382tr
    public String toString() {
        return this.A00.toString();
    }
}
