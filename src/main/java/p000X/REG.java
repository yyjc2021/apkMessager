package p000X;

import com.facebook.blescan.BleScanOperation;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes10.dex */
public abstract class REG implements ListenableFuture {
    public Object A00;
    public Throwable A01;
    public boolean A02;
    public boolean A03;
    public final C1AV A04 = new C1AV();

    public void A02() {
        if (this instanceof C51718Oyn) {
            C51718Oyn c51718Oyn = (C51718Oyn) this;
            synchronized (c51718Oyn) {
                C45197LWs c45197LWs = c51718Oyn.A03;
                if (c45197LWs != null && !c45197LWs.isDone()) {
                    c51718Oyn.A03.cancel(true);
                }
                C51717Oym c51717Oym = c51718Oyn.A05;
                if (c51717Oym != null && !c51717Oym.isDone()) {
                    c51718Oyn.A05.cancel(true);
                }
                BleScanOperation bleScanOperation = c51718Oyn.A01;
                if (bleScanOperation != null && !bleScanOperation.isDone()) {
                    c51718Oyn.A01.cancel(true);
                }
            }
        }
    }

    public synchronized void A03(Object obj) {
        if (!this.A03) {
            this.A00 = obj;
            this.A03 = true;
            this.A04.A01();
            notifyAll();
        }
    }

    public synchronized void A04(Throwable th) {
        if (!this.A03) {
            this.A01 = th;
            this.A03 = true;
            this.A04.A01();
            notifyAll();
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.A04.A02(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean cancel(boolean z) {
        if (this.A03) {
            return false;
        }
        this.A02 = true;
        this.A03 = true;
        if (z) {
            A02();
        }
        notifyAll();
        this.A04.A01();
        return true;
    }

    @Override // java.util.concurrent.Future
    public synchronized Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (!this.A03) {
            if (j > 0) {
                timeUnit.timedWait(this, j);
            } else {
                wait();
            }
        }
        if (!this.A03) {
            throw new TimeoutException();
        }
        if (this.A02) {
            throw new CancellationException();
        }
        Throwable th = this.A01;
        if (th != null) {
            throw new ExecutionException(th);
        }
        return this.A00;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.A02;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.A03;
    }

    @Override // java.util.concurrent.Future
    public synchronized Object get() {
        try {
        } catch (TimeoutException e) {
            throw new ExecutionException(e);
        }
        return get(0L, TimeUnit.MILLISECONDS);
    }
}
