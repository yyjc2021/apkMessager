package p000X;

import com.google.common.base.Preconditions;
import java.util.PriorityQueue;

/* loaded from: classes10.dex */
public final class QP8 {
    public final PriorityQueue A00 = new PriorityQueue(10, QJM.A03);

    public synchronized QJM A00(long j) {
        PriorityQueue priorityQueue;
        while (true) {
            priorityQueue = this.A00;
            if (!priorityQueue.isEmpty()) {
                QJM qjm = (QJM) priorityQueue.peek();
                Preconditions.checkNotNull(qjm);
                if (qjm.A01.A06[qjm.A00].A00 >= j - 100000) {
                    break;
                }
                priorityQueue.poll();
            } else {
                break;
            }
        }
        if (!priorityQueue.isEmpty()) {
            QJM qjm2 = (QJM) priorityQueue.peek();
            Preconditions.checkNotNull(qjm2);
            if (Math.abs(qjm2.A01.A06[qjm2.A00].A00 - j) <= 100000) {
                return (QJM) priorityQueue.poll();
            }
        }
        return null;
    }

    public synchronized void A01(QJM qjm) {
        PriorityQueue priorityQueue = this.A00;
        if (priorityQueue.size() < 200) {
            priorityQueue.add(qjm);
        }
    }
}
