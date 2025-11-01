package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;

/* loaded from: classes9.dex */
public final class N1V {
    public final InterfaceC50553OYf A00 = AbstractC44815L6u.A0Y();

    public synchronized void A00(String str) {
        Future future = (Future) this.A00.AsH(str);
        if (future != null && future.isCancelled()) {
            throw new CancellationException();
        }
    }

    public synchronized void A01(String str, Future future) {
        A00(str);
        this.A00.Cju(str, future);
    }
}
