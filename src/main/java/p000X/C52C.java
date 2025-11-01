package p000X;

import android.os.Handler;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.52C, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C52C {
    public static C79F A01;
    public static final BlockingQueue A02;
    public static final ThreadPoolExecutor A03;
    public Handler A00;

    static {
        final LinkedBlockingQueue<Runnable> linkedBlockingQueue = new LinkedBlockingQueue<Runnable>() { // from class: X.52D
            @Override // java.util.concurrent.LinkedBlockingQueue, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
            public final /* bridge */ boolean contains(Object obj) {
                if (obj == null || (obj instanceof Runnable)) {
                    return super.contains(obj);
                }
                return false;
            }

            @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
            public /* bridge */ /* synthetic */ boolean offer(Object obj) {
                C24750yX.A0G(obj, 0);
                if (size() == 0) {
                    return super.offer(obj);
                }
                return false;
            }

            @Override // java.util.concurrent.LinkedBlockingQueue, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
            public final /* bridge */ boolean remove(Object obj) {
                if (obj == null || (obj instanceof Runnable)) {
                    return super.remove(obj);
                }
                return false;
            }

            @Override // java.util.concurrent.LinkedBlockingQueue, java.util.AbstractCollection, java.util.Collection
            public final /* bridge */ int size() {
                return super.size();
            }
        };
        A02 = linkedBlockingQueue;
        final TimeUnit timeUnit = TimeUnit.SECONDS;
        final C52E c52e = new C52E(10, "WhatsApp Worker");
        C79F c79f = new C79F(c52e, linkedBlockingQueue, timeUnit) { // from class: X.52F
            @Override // java.util.concurrent.ThreadPoolExecutor
            public void afterExecute(Runnable runnable, Throwable th) {
            }

            @Override // java.util.concurrent.ThreadPoolExecutor
            public void beforeExecute(Thread thread, Runnable runnable) {
            }

            @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                C24750yX.A0G(runnable, 0);
                super.execute(runnable);
            }
        };
        A01 = c79f;
        c79f.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: X.52G
            public final AtomicBoolean A00 = new AtomicBoolean();

            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) throws InterruptedException {
                boolean zA0V = C24750yX.A0V(runnable, threadPoolExecutor);
                try {
                    threadPoolExecutor.getQueue().put(runnable);
                } catch (InterruptedException unused) {
                    AnonymousClass001.A16();
                }
                this.A00.getAndSet(zA0V);
            }
        });
        A03 = new C79F(1, Integer.MAX_VALUE, 120L, timeUnit, new SynchronousQueue(), new C52E(0, "High Pri Worker"));
    }
}
