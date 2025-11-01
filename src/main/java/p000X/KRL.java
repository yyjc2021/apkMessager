package p000X;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class KRL implements Runnable {
    public static final String __redex_internal_original_name = "ViewImpressionTracker$impressionTrackerIdleProcessor$1";
    public final /* synthetic */ JUW A00;

    public KRL(JUW juw) {
        this.A00 = juw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JUW juw = this.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C40335JAe c40335JAe = juw.A04;
        if (c40335JAe != null) {
            c40335JAe.A02(arrayListA0t);
        }
        AnonymousClass033 anonymousClass033 = juw.A00;
        int iA01 = anonymousClass033.A01();
        for (int i = 0; i < iA01; i++) {
            C40335JAe c40335JAe2 = (C40335JAe) anonymousClass033.A05(i);
            if (c40335JAe2 != null) {
                c40335JAe2.A02(arrayListA0t);
            }
        }
        juw.A06.Bhg(arrayListA0t);
        if (c40335JAe != null) {
            c40335JAe.A00();
        }
        int iA012 = anonymousClass033.A01();
        for (int i2 = 0; i2 < iA012; i2++) {
            C40335JAe c40335JAe3 = (C40335JAe) anonymousClass033.A05(i2);
            if (c40335JAe3 != null) {
                c40335JAe3.A00();
            }
        }
        for (int iA013 = anonymousClass033.A01() - 1; -1 < iA013; iA013--) {
            anonymousClass033.A05(iA013);
        }
        C0SJ c0sj = juw.A01;
        for (int size = c0sj.size() - 1; -1 < size; size--) {
            c0sj.A06(size);
        }
    }
}
