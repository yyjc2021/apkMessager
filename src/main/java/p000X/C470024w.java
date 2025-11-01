package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.24w */
/* loaded from: classes2.dex */
public final class C470024w implements ListenableFuture {
    public C467523w A00;
    public C469424q A01;
    public final C1AV A03 = new C1AV();
    public boolean A02 = false;
    public final CountDownLatch A04 = new CountDownLatch(1);
    public volatile ListenableFuture A05 = null;

    public C470024w(C469424q c469424q) {
        this.A01 = c469424q;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.A03.A02(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean cancel(boolean z) {
        if (this.A02) {
            return false;
        }
        boolean zCancel = true;
        this.A02 = true;
        if (this.A05 == null) {
            C467523w c467523w = this.A00;
            if (c467523w != null) {
                C469424q c469424q = this.A01;
                C467423v c467423v = c467523w.A00;
                int i = c469424q.A00;
                Iterator it = c467423v.A00.iterator();
                while (it.hasNext()) {
                    C3CU c3cu = (C3CU) it.next();
                    if (!(c3cu instanceof AnonymousClass241) && ((c3cu instanceof C467723y) || !AnonymousClass001.A1S(((C467823z) c3cu).A00.remove(Integer.valueOf(i))))) {
                    }
                }
            }
            this.A04.countDown();
            this.A03.A01();
        } else {
            zCancel = this.A05.cancel(z);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        if (isCancelled()) {
            throw new CancellationException();
        }
        if (this.A05 == null) {
            try {
                this.A04.await(j, timeUnit);
            } catch (InterruptedException unused) {
            }
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        if (this.A05 != null) {
            return this.A05.get(j, timeUnit);
        }
        throw new TimeoutException();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0011  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean isCancelled() {
        boolean z;
        if (this.A02) {
            z = true;
        } else {
            if (this.A05 != null) {
                if (this.A05.isCancelled()) {
                }
            }
            z = false;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0011  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean isDone() {
        boolean z;
        if (this.A02) {
            z = true;
        } else {
            if (this.A05 != null) {
                if (this.A05.isDone()) {
                }
            }
            z = false;
        }
        return z;
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        if (!isCancelled()) {
            if (this.A05 == null) {
                try {
                    this.A04.await();
                } catch (InterruptedException unused) {
                }
            }
            if (!isCancelled()) {
                if (this.A05 != null) {
                    return this.A05.get();
                }
                return null;
            }
            throw new CancellationException();
        }
        throw new CancellationException();
    }
}
