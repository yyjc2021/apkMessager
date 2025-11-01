package p000X;

import android.os.Looper;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2wS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64702wS extends ThreadPoolExecutor {
    public final LinkedBlockingQueue A00;
    public final Semaphore A01;

    public C64702wS(LinkedBlockingQueue linkedBlockingQueue) {
        super(1, 1, 0L, TimeUnit.MILLISECONDS, linkedBlockingQueue, new C19q("rpstore-dispatch", -1));
        this.A00 = linkedBlockingQueue;
        this.A01 = new Semaphore(1);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        this.A01.release();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) throws InterruptedException {
        this.A01.acquire();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper());
        super.execute(runnable);
    }
}
