package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.ExecutionLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4DQ */
/* loaded from: classes3.dex */
public final class C4DQ {
    public boolean A00;
    public boolean A01;
    public final C273418w A0B = C273518x.A00(67344);
    public final C273418w A06 = C273518x.A00(67813);
    public final C273418w A03 = C273518x.A00(65725);
    public final C94794cD A02 = C94794cD.A05.A00();
    public final C273418w A08 = C273518x.A00(16494);
    public final C273418w A07 = C273518x.A00(65750);
    public final C273418w A0A = C273518x.A00(67345);
    public final C273418w A09 = C273518x.A00(68999);
    public final C273418w A04 = C273518x.A00(83233);
    public final C273418w A05 = C273318u.A00(65964);

    public static final C4D5 A00(C4DQ c4dq, int i) {
        return c4dq.A02.A00(C4KQ.A00(937177503, i));
    }

    public static final void A01(C4DQ c4dq, int i) {
        c4dq.A0A.A00.get();
        C141046ik.A00.remove(Integer.valueOf(i));
        c4dq.A05.A00.get();
        ExecutionLogger.activeFlowMarkerEnd(937177503);
    }

    public static final boolean A02(C4DQ c4dq, ThreadKey threadKey) {
        if (ThreadKey.A0Y(threadKey)) {
            return false;
        }
        c4dq.A0A.A00.get();
        C32q c32q = (C32q) C141046ik.A00.get(Integer.valueOf(threadKey.A0z().hashCode()));
        if (c32q == null) {
            c32q = new C32q(ImmutableList.m410of());
        }
        return c32q.A01;
    }

    public final boolean A03(int i) {
        return ((QuickPerformanceLogger) this.A08.A00.get()).isMarkerOn(937177503, i);
    }
}
