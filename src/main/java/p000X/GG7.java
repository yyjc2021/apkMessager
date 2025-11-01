package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public abstract class GG7 {
    public static final boolean A00(ThreadSummary threadSummary) {
        C271918d c271918dA00 = C271918d.A00(67868);
        C271918d c271918dA002 = C271918d.A00(67867);
        if (!C2TH.A04(threadSummary)) {
            return false;
        }
        c271918dA00.get();
        if (C52952Xu.A00(threadSummary) || !C18O.A1Y(((G6M) c271918dA002.get()).A00(threadSummary), true)) {
            return false;
        }
        return C2TH.A08(threadSummary) || (C2TH.A07(threadSummary) && C18N.A1X(C273418w.A08(((C34189GBq) C272118f.A01(69492)).A00), 36318990781201187L));
    }

    public static final boolean A01(ThreadSummary threadSummary) {
        AbstractC272018e.A05(67868);
        C271918d c271918dA00 = C271918d.A00(67867);
        if (C52952Xu.A00(threadSummary) || !C18O.A1Y(((G6M) c271918dA00.get()).A00(threadSummary), true)) {
            return false;
        }
        return ((C34189GBq) C272118f.A01(69492)).A00(threadSummary);
    }
}
