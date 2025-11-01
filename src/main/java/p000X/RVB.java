package p000X;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class RVB implements Runnable {
    public static final String __redex_internal_original_name = "ThreadUtils$3";
    public final /* synthetic */ Callable A00;
    public final /* synthetic */ CountDownLatch A01;
    public final /* synthetic */ C53424QGr A02;
    public final /* synthetic */ C53425QGs A03;

    public RVB(Callable callable, CountDownLatch countDownLatch, C53424QGr c53424QGr, C53425QGs c53425QGs) {
        this.A03 = c53425QGs;
        this.A00 = callable;
        this.A02 = c53424QGr;
        this.A01 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.A03.A00 = this.A00.call();
        } catch (Exception e) {
            this.A02.A00 = e;
        }
        this.A01.countDown();
    }
}
