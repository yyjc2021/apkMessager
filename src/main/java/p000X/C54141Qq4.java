package p000X;

import android.os.MessageQueue;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Qq4 */
/* loaded from: classes10.dex */
public final class C54141Qq4 implements MessageQueue.IdleHandler {

    /* renamed from: $t */
    public final int f3135$t;
    public final Object A00;

    public C54141Qq4(QXO qxo, int i) {
        this.f3135$t = i;
        this.A00 = qxo;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        boolean z;
        int i = this.f3135$t;
        Object obj = this.A00;
        if (i != 0) {
            final QXO qxo = (QXO) obj;
            qxo.A00.post(new Runnable() { // from class: X.RO7
                public static final String __redex_internal_original_name = "PlayerWarmupScheduler$$ExternalSyntheticLambda3";

                @Override // java.lang.Runnable
                public final void run() {
                    C115635cD c115635cD;
                    QXO qxo2 = qxo;
                    ConcurrentLinkedQueue concurrentLinkedQueue = qxo2.A06;
                    int size = concurrentLinkedQueue.size();
                    Map map = qxo2.A05;
                    AbstractC103564sq.A02("PlayerWarmupScheduler", "processQueue, queueSize=%d", AnonymousClass001.A1Z(size + map.size()));
                    AtomicReference atomicReference = qxo2.A08;
                    if (atomicReference == null || (c115635cD = (C115635cD) atomicReference.get()) == null) {
                        return;
                    }
                    if (qxo2.A03.enableWarmupProcessPeriodically) {
                        if (concurrentLinkedQueue.isEmpty() && map.isEmpty()) {
                            return;
                        }
                        QXO.A01(c115635cD, qxo2);
                        return;
                    }
                    do {
                        if (concurrentLinkedQueue.isEmpty() && map.isEmpty()) {
                            return;
                        }
                    } while (QXO.A01(c115635cD, qxo2));
                }
            });
            return true;
        }
        final QXO qxo2 = (QXO) obj;
        qxo2.A00.post(new Runnable() { // from class: X.RO7
            public static final String __redex_internal_original_name = "PlayerWarmupScheduler$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                C115635cD c115635cD;
                QXO qxo22 = qxo2;
                ConcurrentLinkedQueue concurrentLinkedQueue = qxo22.A06;
                int size = concurrentLinkedQueue.size();
                Map map = qxo22.A05;
                AbstractC103564sq.A02("PlayerWarmupScheduler", "processQueue, queueSize=%d", AnonymousClass001.A1Z(size + map.size()));
                AtomicReference atomicReference = qxo22.A08;
                if (atomicReference == null || (c115635cD = (C115635cD) atomicReference.get()) == null) {
                    return;
                }
                if (qxo22.A03.enableWarmupProcessPeriodically) {
                    if (concurrentLinkedQueue.isEmpty() && map.isEmpty()) {
                        return;
                    }
                    QXO.A01(c115635cD, qxo22);
                    return;
                }
                do {
                    if (concurrentLinkedQueue.isEmpty() && map.isEmpty()) {
                        return;
                    }
                } while (QXO.A01(c115635cD, qxo22));
            }
        });
        synchronized (qxo2) {
            if (qxo2.A06.isEmpty() && qxo2.A05.isEmpty()) {
                qxo2.A09 = false;
                z = true;
            } else {
                z = false;
            }
        }
        return !z;
    }
}
