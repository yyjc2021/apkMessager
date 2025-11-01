package p000X;

import java.util.ArrayDeque;
import java.util.List;
import java.util.PriorityQueue;

/* loaded from: classes10.dex */
public final class QZi {
    public RKF A01;
    public final InterfaceC55765Rp0 A04;
    public final ArrayDeque A02 = AbstractC50863Ofy.A11();
    public final ArrayDeque A05 = AbstractC50863Ofy.A11();
    public final PriorityQueue A03 = new PriorityQueue();
    public int A00 = -1;

    public QZi(InterfaceC55765Rp0 interfaceC55765Rp0) {
        this.A04 = interfaceC55765Rp0;
    }

    public static void A00(QZi qZi, int i) {
        List list;
        while (true) {
            PriorityQueue priorityQueue = qZi.A03;
            if (priorityQueue.size() <= i) {
                return;
            }
            RKF rkf = (RKF) priorityQueue.poll();
            int i2 = 0;
            while (true) {
                list = rkf.A01;
                if (i2 >= list.size()) {
                    break;
                }
                qZi.A04.AHx((C6OJ) list.get(i2), rkf.A00);
                qZi.A02.push(list.get(i2));
                i2++;
            }
            list.clear();
            RKF rkf2 = qZi.A01;
            if (rkf2 != null && rkf2.A00 == rkf.A00) {
                qZi.A01 = null;
            }
            qZi.A05.push(rkf);
        }
    }

    public void A01(int i) {
        AbstractC116205dI.A06(C18O.A1S(i));
        this.A00 = i;
        A00(this, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r9 < ((p000X.RKF) r2.peek()).A00) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C6OJ c6oj, long j) {
        int i = this.A00;
        if (i != 0) {
            if (i != -1) {
                PriorityQueue priorityQueue = this.A03;
                if (priorityQueue.size() >= this.A00) {
                }
            }
            ArrayDeque arrayDeque = this.A02;
            C6OJ c6ojA0Q = arrayDeque.isEmpty() ? AbstractC50863Ofy.A0Q() : (C6OJ) arrayDeque.pop();
            c6ojA0Q.A0V(c6oj.A05());
            System.arraycopy(c6oj.A02, c6oj.A01, c6ojA0Q.A02, 0, c6ojA0Q.A05());
            RKF rkf = this.A01;
            if (rkf != null && j == rkf.A00) {
                rkf.A01.add(c6ojA0Q);
                return;
            }
            ArrayDeque arrayDeque2 = this.A05;
            RKF rkf2 = arrayDeque2.isEmpty() ? new RKF() : (RKF) arrayDeque2.pop();
            AbstractC116205dI.A05(AnonymousClass001.A1N((j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1))));
            List list = rkf2.A01;
            AbstractC116205dI.A06(list.isEmpty());
            rkf2.A00 = j;
            list.add(c6ojA0Q);
            this.A03.add(rkf2);
            this.A01 = rkf2;
            int i2 = this.A00;
            if (i2 != -1) {
                A00(this, i2);
                return;
            }
            return;
        }
        this.A04.AHx(c6oj, j);
    }
}
