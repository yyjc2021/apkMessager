package p000X;

import java.util.concurrent.locks.Lock;

/* loaded from: classes9.dex */
public final class O9J implements Runnable {
    public static final String __redex_internal_original_name = "zav";
    public final /* synthetic */ C49885O2m A00;

    public O9J(C49885O2m c49885O2m) {
        this.A00 = c49885O2m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C49885O2m c49885O2m = this.A00;
        Lock lock = c49885O2m.A0C;
        lock.lock();
        try {
            C49885O2m.A02(c49885O2m);
        } finally {
            lock.unlock();
        }
    }
}
