package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.OHa */
/* loaded from: classes9.dex */
public final class ThreadFactoryC50215OHa implements ThreadFactory {
    public AtomicInteger A00 = new AtomicInteger();
    public final /* synthetic */ String A01;

    public ThreadFactoryC50215OHa(String str) {
        this.A01 = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(new RunnableC50076OBo(this, runnable), AbstractC10760Rg.A0V(this.A01, this.A00.getAndIncrement()));
    }
}
