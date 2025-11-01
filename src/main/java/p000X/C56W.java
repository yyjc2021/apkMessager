package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.56W, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C56W implements Runnable {
    public static final String __redex_internal_original_name = "TimeoutFuture$Fire";
    public C56V A00;

    @Override // java.lang.Runnable
    public void run() {
        C56V c56v = this.A00;
        if (c56v != null) {
            boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
            ListenableFuture listenableFuture = c56v.A00;
            if (listenableFuture != null) {
                this.A00 = null;
                if (listenableFuture.isDone()) {
                    c56v.setFuture(listenableFuture);
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = c56v.A01;
                    c56v.A01 = null;
                    String strA0v = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (jAbs > 10) {
                                strA0v = AbstractC10760Rg.A0v("Timed out", " (timeout delayed by ", " ms after scheduled time)", jAbs);
                            }
                        } catch (Throwable th) {
                            c56v.setException(new C160257fB(strA0v));
                            throw th;
                        }
                    }
                    c56v.setException(new C160257fB(AnonymousClass001.A0Z(listenableFuture, ": ", AnonymousClass001.A0n(strA0v))));
                } finally {
                    listenableFuture.cancel(true);
                }
            }
        }
    }
}
