package p000X;

import java.util.concurrent.ThreadFactory;

/* renamed from: X.OHb */
/* loaded from: classes9.dex */
public final class ThreadFactoryC50216OHb implements ThreadFactory {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C47932Mqi A02;

    public ThreadFactoryC50216OHb(C47932Mqi c47932Mqi, int i, int i2) {
        this.A02 = c47932Mqi;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(new RunnableC50066OBe(this, runnable), AbstractC10760Rg.A0V("TigonStreamUploadExecutor", this.A00));
    }
}
