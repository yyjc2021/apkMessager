package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2Te */
/* loaded from: classes2.dex */
public final class C52252Te extends AbstractExecutorService implements InterfaceExecutorServiceC76773hM {
    public final C4H7 A03;
    public final Executor A04;
    public final ExecutorService A01 = new AbstractExecutorService(C0RG.A00) { // from class: X.2Tg
        public final Integer A00;

        public C52262Tg(Integer num) {
            this.A00 = num;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j, TimeUnit timeUnit) {
            return false;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.A01.A00(this.A00, runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return false;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return false;
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
        }

        @Override // java.util.concurrent.ExecutorService
        public List shutdownNow() {
            return null;
        }
    };
    public final ExecutorService A02 = new AbstractExecutorService(C0RG.A01) { // from class: X.2Tg
        public final Integer A00;

        public C52262Tg(Integer num) {
            this.A00 = num;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j, TimeUnit timeUnit) {
            return false;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.A01.A00(this.A00, runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return false;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return false;
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
        }

        @Override // java.util.concurrent.ExecutorService
        public List shutdownNow() {
            return null;
        }
    };
    public final ExecutorService A00 = new AbstractExecutorService(C0RG.A0C) { // from class: X.2Tg
        public final Integer A00;

        public C52262Tg(Integer num) {
            this.A00 = num;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j, TimeUnit timeUnit) {
            return false;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.A01.A00(this.A00, runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return false;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return false;
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
        }

        @Override // java.util.concurrent.ExecutorService
        public List shutdownNow() {
            return null;
        }
    };

    public C52252Te(String str, Executor executor, int i) {
        Executor lwr;
        PriorityBlockingQueue priorityBlockingQueue = new PriorityBlockingQueue(11, new C52272Th());
        if (!(executor instanceof C1AL)) {
            lwr = new LWR(str, priorityBlockingQueue, executor, i);
        } else {
            if (i > priorityBlockingQueue.remainingCapacity()) {
                AnonymousClass066.A04(false);
                throw C0RU.createAndThrow();
            }
            C1AL c1al = (C1AL) executor;
            lwr = c1al.A02.DM1(c1al, str, i);
        }
        if (lwr instanceof C4H7) {
            this.A03 = (C4H7) lwr;
        } else {
            this.A04 = lwr;
        }
    }

    public void A00(Integer num, Runnable runnable) {
        EnumC275319x enumC275319x;
        Preconditions.checkNotNull(runnable);
        C4H7 c4h7 = this.A03;
        if (c4h7 == null) {
            execute(new C74763bj(num, runnable));
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            enumC275319x = EnumC275319x.A05;
        } else if (iIntValue == 1) {
            enumC275319x = EnumC275319x.A03;
        } else {
            if (iIntValue != 2) {
                throw AbstractC10760Rg.A04("Bad taskPriority: ", "LOW");
            }
            enumC275319x = EnumC275319x.A04;
        }
        C1AL.A01(enumC275319x, (C1AL) c4h7, C0RG.A00, null, runnable, null, TimeUnit.NANOSECONDS, 0L, 0L);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.Executor
    @NeverInline
    public void execute(Runnable runnable) {
        Executor executor = this.A03;
        if (executor == null) {
            executor = this.A04;
            Preconditions.checkNotNull(executor);
        }
        executor.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw AnonymousClass001.A0p();
    }
}
