package p000X;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Cx5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27544Cx5 {
    public EAN A00;
    public Runnable A01;
    public ScheduledExecutorService A02;
    public ScheduledFuture A03;
    public boolean A04;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.Cx5) */
    public static synchronized void A00(final C27544Cx5 c27544Cx5) {
        ScheduledFuture scheduledFuture;
        synchronized (c27544Cx5) {
            if (c27544Cx5.A04 && ((scheduledFuture = c27544Cx5.A03) == null || scheduledFuture.isDone() || c27544Cx5.A03.isCancelled())) {
                c27544Cx5.A03 = c27544Cx5.A02.schedule(new Runnable() { // from class: X.DeW
                    public static final String __redex_internal_original_name = "ScheduledObservable$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C27544Cx5 c27544Cx52 = this.A00;
                        synchronized (c27544Cx52) {
                            c27544Cx52.A03 = null;
                            if (c27544Cx52.A04) {
                                Runnable runnable = c27544Cx52.A01;
                                if (runnable != null) {
                                    try {
                                        runnable.run();
                                    } catch (Exception e) {
                                        c27544Cx52.A00.softReport("OxygenInstallSDK_UNEXPECTED_THREAD_EXCEPTION", e);
                                    }
                                }
                                C27544Cx5.A00(c27544Cx52);
                            }
                        }
                    }
                }, 500L, TimeUnit.MILLISECONDS);
            }
        }
    }

    public synchronized void A01(boolean z) {
        this.A04 = z;
        if (z) {
            A00(this);
        } else {
            ScheduledFuture scheduledFuture = this.A03;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.A03 = null;
            }
        }
    }
}
