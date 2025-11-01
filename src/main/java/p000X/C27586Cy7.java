package p000X;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.Cy7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27586Cy7 {
    public final EAN A00;
    public final ScheduledExecutorService A01;

    public C27586Cy7(EAN ean) {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.A00 = ean;
        this.A01 = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
    }

    public void A00() {
        ScheduledExecutorService scheduledExecutorService = this.A01;
        try {
            if (scheduledExecutorService.isShutdown()) {
                return;
            }
            scheduledExecutorService.shutdownNow();
        } catch (Throwable th) {
            this.A00.softReport("OxygenInstallSDK_UNEXPECTED_THREAD_EXCEPTION", th);
        }
    }

    public void A01(final Runnable runnable) {
        try {
            ScheduledExecutorService scheduledExecutorService = this.A01;
            if (scheduledExecutorService.isShutdown()) {
                return;
            }
            scheduledExecutorService.submit(new Runnable() { // from class: X.DgP
                public static final String __redex_internal_original_name = "ExecutorManager$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C27586Cy7 c27586Cy7 = this.A00;
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        c27586Cy7.A00.softReport("OxygenInstallSDK_UNEXPECTED_THREAD_EXCEPTION", th);
                    }
                }
            });
        } catch (Throwable th) {
            this.A00.softReport("OxygenInstallSDK_UNEXPECTED_THREAD_EXCEPTION", th);
        }
    }
}
