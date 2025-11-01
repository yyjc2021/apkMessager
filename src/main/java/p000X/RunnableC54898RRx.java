package p000X;

import java.util.concurrent.CountDownLatch;

/* renamed from: X.RRx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54898RRx implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$executeOnRenderThreadSync$1";
    public final /* synthetic */ Runnable A00;
    public final /* synthetic */ CountDownLatch A01;

    public RunnableC54898RRx(Runnable runnable, CountDownLatch countDownLatch) {
        this.A00 = runnable;
        this.A01 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.A00.run();
        } finally {
            this.A01.countDown();
        }
    }
}
