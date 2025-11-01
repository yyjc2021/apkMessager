package p000X;

import java.util.Queue;

/* renamed from: X.MzG, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48322MzG {
    public final Queue A01 = C18N.A11();
    public final C273418w A00 = AbstractC93734aB.A0W();

    public final synchronized void A00(MRN mrn, Integer num) {
        MRN mrn2;
        C1CI c1ciA07;
        Runnable runnableC50025O8t;
        if (num.intValue() != 0) {
            Queue queue = this.A01;
            if (!queue.isEmpty()) {
                MRN mrn3 = (MRN) queue.peek();
                if ((mrn3 != null ? mrn3.A01 : null) == mrn.A01) {
                    queue.remove();
                }
                while (queue.size() > 1 && queue.peek() != null) {
                    MRN mrn4 = (MRN) queue.peek();
                    if (mrn4 == null) {
                        queue.remove();
                    } else if (mrn4.A00 != null) {
                        break;
                    } else {
                        queue.remove();
                    }
                }
                if (queue.size() > 1) {
                    c1ciA07 = C273418w.A07(this.A00);
                    runnableC50025O8t = new RunnableC50026O8u(this);
                    c1ciA07.A06(runnableC50025O8t);
                }
            }
        } else {
            Queue queue2 = this.A01;
            queue2.add(mrn);
            if (queue2.size() == 1 && (mrn2 = (MRN) queue2.peek()) != null && mrn2.A00 != null) {
                c1ciA07 = C273418w.A07(this.A00);
                runnableC50025O8t = new RunnableC50025O8t(this);
                c1ciA07.A06(runnableC50025O8t);
            }
        }
    }
}
