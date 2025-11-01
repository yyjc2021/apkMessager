package p000X;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Jkg */
/* loaded from: classes8.dex */
public final class C41625Jkg {
    public C45441zC A00;
    public AnonymousClass713 A01;
    public ScheduledExecutorService A02;
    public AtomicBoolean A03;
    public AtomicReference A04;
    public AtomicReference A05;
    public AtomicReference A06;

    public static final void A00(C41625Jkg c41625Jkg) {
        Future future = (Future) c41625Jkg.A04.getAndSet(null);
        if (future != null) {
            future.cancel(false);
        }
    }

    public static final void A01(C41625Jkg c41625Jkg) {
        A00(c41625Jkg);
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) c41625Jkg.A05.get();
        if (interfaceC164647mX == null || c41625Jkg.A01.A01(interfaceC164647mX)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() % 1000;
        c41625Jkg.A04.set(c41625Jkg.A02.schedule(new KTU(c41625Jkg), jCurrentTimeMillis, TimeUnit.MILLISECONDS));
    }
}
