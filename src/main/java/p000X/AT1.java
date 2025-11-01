package p000X;

import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledFuture;

/* loaded from: classes5.dex */
public final class AT1 implements Runnable {
    public static final String __redex_internal_original_name = "CVCSubscriptionManager$removeSubscription$1";
    public final /* synthetic */ QOH A00;
    public final /* synthetic */ Object A01;

    public AT1(QOH qoh, Object obj) {
        this.A00 = qoh;
        this.A01 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QOH qoh = this.A00;
        Object obj = this.A01;
        Random random = QOH.A05;
        List list = qoh.A03;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object obj2 = ((Reference) it.next()).get();
            if (obj2 != null && obj2.equals(obj)) {
                it.remove();
            }
        }
        if (qoh.A04 == null || !list.isEmpty()) {
            return;
        }
        ScheduledFuture scheduledFuture = qoh.A04;
        if (scheduledFuture == null) {
            throw AnonymousClass001.A0O();
        }
        scheduledFuture.cancel(false);
        qoh.A04 = null;
    }
}
