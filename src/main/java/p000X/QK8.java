package p000X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes10.dex */
public final class QK8 {
    public static ExecutorService A05;
    public static boolean A06;
    public double A00;
    public int A01;
    public int A02;
    public C52755Psq A03;
    public InterfaceC55739Rne[] A04;

    public static final void A00(QK8 qk8, Runnable runnable) {
        ExecutorService executorServiceNewSingleThreadExecutor;
        synchronized (qk8) {
            executorServiceNewSingleThreadExecutor = A05;
            if (executorServiceNewSingleThreadExecutor == null) {
                executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new RYS(qk8));
                A05 = executorServiceNewSingleThreadExecutor;
            }
        }
        if (executorServiceNewSingleThreadExecutor != null) {
            executorServiceNewSingleThreadExecutor.execute(runnable);
        }
    }
}
