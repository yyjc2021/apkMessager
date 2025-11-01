package p000X;

import com.google.common.base.Preconditions;
import java.util.PriorityQueue;

/* renamed from: X.1AJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1AJ {
    public int A00;
    public final PriorityQueue A01;

    public C1AJ(int i) {
        if (i < Integer.MAX_VALUE) {
            this.A01 = new PriorityQueue(i, C19g.A01);
        }
    }

    public void A00(C1AQ c1aq) {
        this.A00++;
        PriorityQueue priorityQueue = this.A01;
        if (priorityQueue != null) {
            priorityQueue.offer(c1aq);
            if (this.A00 != priorityQueue.size()) {
                Preconditions.checkState(false);
                throw C0RU.createAndThrow();
            }
        }
    }

    public void A01(C1AQ c1aq) {
        this.A00--;
        PriorityQueue priorityQueue = this.A01;
        if (priorityQueue != null) {
            boolean zRemove = priorityQueue.remove(c1aq);
            if (zRemove) {
                if (this.A00 == priorityQueue.size()) {
                    return;
                } else {
                    zRemove = false;
                }
            }
            Preconditions.checkState(zRemove);
            throw C0RU.createAndThrow();
        }
    }
}
