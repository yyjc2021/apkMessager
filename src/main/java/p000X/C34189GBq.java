package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GBq */
/* loaded from: classes7.dex */
public final class C34189GBq {
    public final C273418w A00 = C273518x.A00(68618);

    public final boolean A00(ThreadSummary threadSummary) {
        ThreadKey threadKey = threadSummary.A0i;
        if (ThreadKey.A0i(threadKey) || C2TH.A08(threadSummary)) {
            return true;
        }
        if (C2TH.A07(threadSummary) && C18N.A1X(C273418w.A08(this.A00), 36318990781201187L)) {
            return true;
        }
        return ThreadKey.A0m(threadKey) && !C2TH.A04(threadSummary);
    }

    public final boolean A01(ThreadSummary threadSummary) {
        if (ThreadKey.A0i(ECI.A0O(threadSummary))) {
            return true;
        }
        if (C2TH.A08(threadSummary)) {
            if (C18N.A1V(C1DO.A0A, C273418w.A08(this.A00), 2342161999995091750L)) {
                return true;
            }
        }
        if (C2TH.A07(threadSummary)) {
            if (C18N.A1V(C1DO.A0A, C273418w.A08(this.A00), 2342161999995026213L)) {
                return true;
            }
        }
        return ThreadKey.A0m(ECI.A0O(threadSummary)) && !C2TH.A04(threadSummary);
    }
}
