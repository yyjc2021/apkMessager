package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O66 implements Closeable, LifecycleObserver, InterfaceC60212UDr {
    public static final C47865Mpa A05 = new C47865Mpa("MobileVisionBase", "");
    public C47867Mpc A00;
    public AnonymousClass416 A01;
    public SST A02;
    public Executor A03;
    public AtomicBoolean A04;

    @Override // java.io.Closeable, java.lang.AutoCloseable, p000X.InterfaceC60212UDr
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public synchronized void close() {
        if (!this.A04.getAndSet(true)) {
            this.A00.A00.A00.A0G(null);
            SST sst = this.A02;
            Executor executor = this.A03;
            if (((MXT) sst).A02.get() <= 0) {
                throw new IllegalStateException();
            }
            AnonymousClass415 anonymousClass415 = new AnonymousClass415();
            RunnableC49969O6g runnableC49969O6g = new RunnableC49969O6g();
            runnableC49969O6g.A01 = sst;
            runnableC49969O6g.A00 = anonymousClass415;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((MXT) sst).A00.A02(executor, runnableC49969O6g);
        }
    }
}
