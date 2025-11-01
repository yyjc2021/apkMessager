package p000X;

import android.os.Looper;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.83f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class ThreadFactoryC1723883f implements ThreadFactory {
    public final int A00;
    public final AtomicInteger A01 = new AtomicInteger(1);

    public ThreadFactoryC1723883f(int i) {
        this.A00 = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        C02M.A05("LayoutThreadFactory.newThread", 1186696865);
        try {
            Thread thread = new Thread(new Runnable() { // from class: X.83g
                public static final String __redex_internal_original_name = "LayoutThreadPoolExecutor$LayoutThreadFactory$newThread$wrapperRunnable$1";

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC13400bm.A00(this.A00.A00, 845607123);
                    Looper.prepare();
                    runnable.run();
                }
            }, AbstractC10760Rg.A0V("LayoutPoolThread", this.A01.getAndIncrement()));
            C02M.A00(890975679);
            return thread;
        } catch (Throwable th) {
            C02M.A00(1914348753);
            throw th;
        }
    }
}
