package p000X;

import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Hbq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C36703Hbq {
    public RunnableFuture A00;
    public Object A01;
    public final AtomicInteger A02 = new AtomicInteger(-1);

    public C36703Hbq(String str, Callable callable) {
        this.A00 = AbstractC29681Kj.A00(str, new FutureTask(callable));
    }

    public final Object A00() throws Throwable {
        RunnableFuture runnableFuture;
        Object objA00;
        synchronized (this) {
            runnableFuture = this.A00;
            objA00 = this.A01;
        }
        if (objA00 == null) {
            if (runnableFuture == null) {
                throw C18N.A0j();
            }
            AtomicInteger atomicInteger = this.A02;
            if (atomicInteger.compareAndSet(-1, Process.myTid())) {
                runnableFuture.run();
            }
            objA00 = C2IO.A00(runnableFuture, atomicInteger.get());
            synchronized (this) {
                this.A01 = objA00;
                this.A00 = null;
            }
            if (this instanceof C36819Hdn) {
                C24750yX.A0G(objA00, 0);
                ((C36819Hdn) this).A01 = null;
                return objA00;
            }
        }
        return objA00;
    }

    public final boolean A01() {
        RunnableFuture runnableFuture;
        synchronized (this) {
            runnableFuture = this.A00;
        }
        return runnableFuture == null || runnableFuture.isDone();
    }
}
