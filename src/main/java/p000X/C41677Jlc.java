package p000X;

import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Jlc */
/* loaded from: classes8.dex */
public final class C41677Jlc {
    public Future A00;
    public final C0M4 A02 = C271818c.A00(16426);
    public final Set A01 = AnonymousClass001.A0x();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.Jlc) */
    public static synchronized void A00(C41677Jlc c41677Jlc) {
        synchronized (c41677Jlc) {
            c41677Jlc.A00 = ((ScheduledExecutorService) c41677Jlc.A02.get()).schedule(new KSX(c41677Jlc), 1L, TimeUnit.SECONDS);
        }
    }

    public synchronized void A01(InterfaceC44121KrR interfaceC44121KrR) {
        Future future;
        Set set = this.A01;
        set.remove(interfaceC44121KrR);
        if (set.isEmpty()) {
            if (AbstractC85763z2.A02(this.A00) && (future = this.A00) != null) {
                future.cancel(true);
            }
        }
    }
}
