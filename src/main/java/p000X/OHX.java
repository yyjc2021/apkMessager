package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class OHX implements ThreadFactory {
    public String A00;
    public AtomicInteger A01;

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, AbstractC10760Rg.A0V(this.A00, this.A01.getAndIncrement()));
    }
}
