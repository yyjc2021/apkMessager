package p000X;

import java.util.concurrent.CountDownLatch;

/* renamed from: X.ROn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54821ROn implements Runnable {
    public static final String __redex_internal_original_name = "TextureEglRenderer$onSurfaceTextureDestroyed$1";
    public final /* synthetic */ CountDownLatch A00;

    public RunnableC54821ROn(CountDownLatch countDownLatch) {
        this.A00 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.countDown();
    }
}
