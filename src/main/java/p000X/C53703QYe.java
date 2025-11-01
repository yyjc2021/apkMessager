package p000X;

import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.QYe */
/* loaded from: classes10.dex */
public final class C53703QYe {
    public ExecutorService A00;
    public final Deque A01 = AbstractC50863Ofy.A11();
    public final Deque A02 = AbstractC50863Ofy.A11();
    public final Deque A03 = AbstractC50863Ofy.A11();

    public static void A00(C53703QYe c53703QYe) {
        int i;
        ExecutorService threadPoolExecutor;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        synchronized (c53703QYe) {
            Iterator it = c53703QYe.A01.iterator();
            while (it.hasNext()) {
                C55473RiT c55473RiT = (C55473RiT) it.next();
                Deque deque = c53703QYe.A02;
                if (deque.size() < 64) {
                    if (c55473RiT.A01.get() < 5) {
                        it.remove();
                        c55473RiT.A01.incrementAndGet();
                        arrayListA0t.add(c55473RiT);
                        deque.add(c55473RiT);
                    }
                }
            }
            c53703QYe.A02.size();
            c53703QYe.A03.size();
        }
        int size = arrayListA0t.size();
        for (i = 0; i < size; i++) {
            C55473RiT c55473RiT2 = (C55473RiT) arrayListA0t.get(i);
            synchronized (c53703QYe) {
                threadPoolExecutor = c53703QYe.A00;
                if (threadPoolExecutor == null) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue = new SynchronousQueue();
                    byte[] bArr = AbstractC54088QoN.A07;
                    threadPoolExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new RYM("OkHttp Dispatcher", false));
                    c53703QYe.A00 = threadPoolExecutor;
                }
            }
            try {
                try {
                    threadPoolExecutor.execute(c55473RiT2);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    RK6 rk6 = c55473RiT2.A02;
                    rk6.A02.A01(interruptedIOException);
                    c55473RiT2.A00.A00(interruptedIOException);
                    rk6.A00.A0G.A01(c55473RiT2);
                }
            } catch (Throwable th) {
                c55473RiT2.A02.A00.A0G.A01(c55473RiT2);
                throw th;
            }
        }
    }

    public void A01(C55473RiT c55473RiT) {
        c55473RiT.A01.decrementAndGet();
        Deque deque = this.A02;
        synchronized (this) {
            if (!deque.remove(c55473RiT)) {
                throw AnonymousClass001.A0J("Call wasn't in-flight!");
            }
        }
        A00(this);
    }
}
