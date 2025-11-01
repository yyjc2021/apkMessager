package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0SC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0SC extends C0SB {
    public static final Executor A02 = new Executor() { // from class: X.0SA
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C0SC.A00().A01(runnable);
        }
    };
    public static volatile C0SC A03;
    public C0SB A00;
    public final C0SB A01;

    public static C0SC A00() {
        if (A03 == null) {
            synchronized (C0SC.class) {
                if (A03 == null) {
                    A03 = new C0SC();
                }
            }
        }
        return A03;
    }

    @Override // p000X.C0SB
    public void A01(Runnable runnable) {
        this.A00.A01(runnable);
    }

    @Override // p000X.C0SB
    public void A02(Runnable runnable) {
        this.A00.A02(runnable);
    }

    @Override // p000X.C0SB
    public boolean A03() {
        return this.A00.A03();
    }

    public C0SC() {
        C0SB c0sb = new C0SB() { // from class: X.0SF
            public final Object A00 = AnonymousClass001.A0S();
            public final ExecutorService A01 = Executors.newFixedThreadPool(4, new ThreadFactory() { // from class: X.0SD
                public final AtomicInteger A00 = new AtomicInteger(0);

                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable);
                    thread.setName(AbstractC10760Rg.A0V("arch_disk_io_", this.A00.getAndIncrement()));
                    return thread;
                }
            });
            public volatile Handler A02;

            @Override // p000X.C0SB
            public void A01(Runnable runnable) {
                this.A01.execute(runnable);
            }

            @Override // p000X.C0SB
            public void A02(Runnable runnable) {
                if (this.A02 == null) {
                    synchronized (this.A00) {
                        if (this.A02 == null) {
                            this.A02 = Handler.createAsync(Looper.getMainLooper());
                        }
                    }
                }
                this.A02.post(runnable);
            }

            @Override // p000X.C0SB
            public boolean A03() {
                return Looper.getMainLooper().getThread() == Thread.currentThread();
            }
        };
        this.A01 = c0sb;
        this.A00 = c0sb;
    }
}
