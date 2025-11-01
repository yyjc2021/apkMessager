package p000X;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class RcX extends PhantomReference {
    public static final ReferenceQueue A03 = new ReferenceQueue();
    public static final ConcurrentHashMap A04 = AbstractC50863Ofy.A15();
    public static final ThreadPoolExecutor A05 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 10, TimeUnit.SECONDS, new SynchronousQueue(), RYO.A00);
    public final AtomicBoolean A00;
    public final AtomicLong A01;
    public final Function1 A02;

    public RcX(Object obj, Function1 function1, long j) {
        super(obj, A03);
        this.A02 = function1;
        this.A00 = AbstractC36435HSq.A1K(false);
        this.A01 = new AtomicLong(0L);
        AbstractC93734aB.A1U(this, A04, true);
        if (this.A00.compareAndSet(false, true)) {
            this.A01.set(j);
        } else {
            if (this.A01.get() != 0) {
                throw AnonymousClass001.A0P("Native instance is already initialized");
            }
            throw AnonymousClass001.A0P("Native instance has been released and must not be used anymore");
        }
    }

    public final long A00() {
        long j = this.A01.get();
        if (!this.A00.get()) {
            throw AnonymousClass001.A0P("Native instance has not been initialized");
        }
        if (j != 0) {
            return j;
        }
        throw AnonymousClass001.A0P("Native instance has been released and must not be used anymore");
    }
}
