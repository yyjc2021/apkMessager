package p000X;

import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.ref.ReferenceQueue;

/* renamed from: X.2cD */
/* loaded from: classes2.dex */
public final class C54712cD implements InterfaceC89394Ex {
    public final Stopwatch A00;
    public final SettableFuture A01;
    public volatile InterfaceC89394Ex A02;

    public C54712cD(InterfaceC89394Ex oldValue) {
        this.A01 = new SettableFuture();
        this.A00 = new Stopwatch();
        this.A02 = oldValue;
    }

    public ListenableFuture A00(C3Jf key, Object loader) {
        C4H6 fj2;
        Stopwatch stopwatch;
        boolean z;
        try {
            stopwatch = this.A00;
            z = !stopwatch.isRunning;
        } catch (Throwable th) {
            fj2 = this.A01;
            if (!fj2.setException(th)) {
                fj2 = new FJ2();
                fj2.setException(th);
            }
            if (th instanceof InterruptedException) {
                AnonymousClass001.A16();
            }
        }
        if (!z) {
            Preconditions.checkState(z, "This stopwatch is already running.");
            throw C0RU.createAndThrow();
        }
        stopwatch.isRunning = true;
        stopwatch.startTick = stopwatch.ticker.read();
        Object obj = this.A02.get();
        if (obj != null) {
            return C2AA.A02(new C62552sP(this, 11), key.A00(loader, obj), C1E5.A01);
        }
        Object objA01 = key.A01(loader);
        fj2 = this.A01;
        if (!fj2.set(objA01)) {
            return C1E6.A09(objA01);
        }
        return fj2;
    }

    @Override // p000X.InterfaceC89394Ex
    public InterfaceC89394Ex AId(AnonymousClass441 queue, Object value, ReferenceQueue entry) {
        return this;
    }

    @Override // p000X.InterfaceC89394Ex
    public AnonymousClass441 AmT() {
        return null;
    }

    @Override // p000X.InterfaceC89394Ex
    public int BOZ() {
        return this.A02.BOZ();
    }

    @Override // p000X.InterfaceC89394Ex
    public boolean BV1() {
        return this.A02.BV1();
    }

    @Override // p000X.InterfaceC89394Ex
    public boolean BYo() {
        return true;
    }

    @Override // p000X.InterfaceC89394Ex
    public void BmX(Object newValue) {
        if (newValue != null) {
            this.A01.set(newValue);
        } else {
            this.A02 = ConcurrentMapC31751Wg.A0M;
        }
    }

    @Override // p000X.InterfaceC89394Ex
    public Object DLH() {
        return C1FZ.A00(this.A01);
    }

    @Override // p000X.InterfaceC89394Ex
    public Object get() {
        return this.A02.get();
    }

    public C54712cD() {
        this(ConcurrentMapC31751Wg.A0M);
    }
}
