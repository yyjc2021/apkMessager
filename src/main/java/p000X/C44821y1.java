package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1y1 */
/* loaded from: classes2.dex */
public final class C44821y1 {
    public ListenableFuture A00;
    public InterfaceScheduledFutureC90124Ik A01;
    public boolean A02;
    public final Runnable A05;
    public final C273418w A04 = C273518x.A00(16399);
    public final C273418w A03 = C273518x.A00(65729);

    public C44821y1(Runnable runnable) {
        this.A05 = runnable;
    }

    public static final void A00(final C44821y1 c44821y1) {
        if (c44821y1.A00 == null) {
            InterfaceScheduledFutureC90124Ik interfaceScheduledFutureC90124Ik = c44821y1.A01;
            if (interfaceScheduledFutureC90124Ik != null) {
                if (interfaceScheduledFutureC90124Ik instanceof Future) {
                    interfaceScheduledFutureC90124Ik.cancel(false);
                }
                c44821y1.A01 = null;
            }
            c44821y1.A00 = ((AbstractC89874Hd) c44821y1.A03.A00.get()).submit(new Runnable() { // from class: X.5ll
                public static final String __redex_internal_original_name = "ImpressionTrackerIdleProcessor$ensureIdleProcessingScheduledAsap$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C44821y1 c44821y12 = this.A00;
                    c44821y12.A00 = null;
                    c44821y12.A05.run();
                }
            });
        }
    }

    public final void A01() {
        if (!this.A02) {
            A00(this);
        } else if (this.A00 == null && this.A01 == null) {
            this.A01 = ((AnonymousClass451) this.A04.A00.get()).schedule(new Runnable() { // from class: X.263
                public static final String __redex_internal_original_name = "ImpressionTrackerIdleProcessor$ensureIdleProcessingScheduledEventually$1";

                public AnonymousClass263() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C44821y1.A00(this.A00);
                }
            }, TimeUnit.MINUTES, 5L);
        }
    }
}
