package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class OHZ implements ThreadFactory {
    public AtomicInteger A00 = new AtomicInteger();
    public final /* synthetic */ int A01;

    public OHZ(int i) {
        this.A01 = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(new RunnableC50065OBd(this, runnable), AbstractC10760Rg.A0V("TigonStreamUpload", this.A00.getAndIncrement()));
    }
}
