package p000X;

import java.util.Random;
import java.util.concurrent.ScheduledFuture;

/* loaded from: classes5.dex */
public final class AT0 implements Runnable {
    public static final String __redex_internal_original_name = "CVCSubscriptionManager$addSubscription$1";
    public final /* synthetic */ QOH A00;
    public final /* synthetic */ Object A01;

    public AT0(QOH qoh, Object obj) {
        this.A00 = qoh;
        this.A01 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QOH qoh = this.A00;
        Object obj = this.A01;
        Random random = QOH.A05;
        qoh.A03.add(AbstractC93734aB.A1C(obj));
        ScheduledFuture scheduledFuture = qoh.A04;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        qoh.A02.run();
    }
}
