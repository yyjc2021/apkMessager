package p000X;

import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.2rn */
/* loaded from: classes2.dex */
public final class C62172rn {
    public long A00;
    public final C273418w A01 = C273518x.A00(65687);

    public static C62162rm A00(C45611zV c45611zV, long j, boolean z, boolean z2) {
        A01(C45611zV.A03(c45611zV)).flowAnnotate(j, "iab_account_match_account_cache", z);
        A01(C45611zV.A03(c45611zV)).flowAnnotate(j, "internally_resolvable_intent_cache", z2);
        return C45611zV.A02(c45611zV);
    }

    public static final UserFlowLogger A01(C62172rn c62172rn) {
        return (UserFlowLogger) C273418w.A0D(c62172rn.A01);
    }

    public final long A02(Integer num) {
        long jGenerateNewFlowId = A01(this).generateNewFlowId(5512275);
        this.A00 = jGenerateNewFlowId;
        C18O.A1I(A01(this), AbstractC34255GEz.A00(num), jGenerateNewFlowId, false);
        return jGenerateNewFlowId;
    }

    public final void A03(long j, boolean z) {
        long j2 = this.A00;
        UserFlowLogger userFlowLoggerA01 = A01(this);
        if (j == j2) {
            userFlowLoggerA01.flowAnnotate(j, "used_iab", z);
            A01(this).flowEndSuccess(j);
        } else {
            userFlowLoggerA01.flowMarkPoint(j, "POINT_CANCEL_STALE_FLOW");
            A01(this).flowEndCancel(j, CancelReason.SYSTEM_CANCELLED);
        }
    }
}
