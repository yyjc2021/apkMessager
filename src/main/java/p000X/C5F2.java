package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.5F2 */
/* loaded from: classes4.dex */
public final class C5F2 {
    public long A00;
    public boolean A01;
    public final C273418w A02 = C273518x.A00(65687);

    public static final UserFlowLogger A00(C5F2 c5f2) {
        return AbstractC93744aC.A0O(c5f2.A02);
    }

    public final long A01(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        long jGenerateNewFlowId;
        this.A01 = z;
        if (z) {
            jGenerateNewFlowId = AbstractC93744aC.A0O(this.A02).generateNewFlowId(238951310);
        } else {
            if (this.A00 != 0) {
                AbstractC93744aC.A0O(this.A02).flowMarkPoint(this.A00, AbstractC36434HSp.A00(287));
                AbstractC93744aC.A0O(this.A02).flowEndCancel(this.A00, CancelReason.SYSTEM_CANCELLED);
            }
            jGenerateNewFlowId = AbstractC93744aC.A0O(this.A02).generateNewFlowId(238951310);
            this.A00 = jGenerateNewFlowId;
        }
        UserFlowConfig userFlowConfig = new UserFlowConfig("zero_balance_detection", false);
        userFlowConfig.mTtlMs = 300000L;
        AbstractC93744aC.A0O(this.A02).flowStart(jGenerateNewFlowId, userFlowConfig);
        AbstractC93744aC.A0O(this.A02).flowAnnotate(jGenerateNewFlowId, "carrier_id", str);
        AbstractC93744aC.A0O(this.A02).flowAnnotate(jGenerateNewFlowId, ECE.A00(63), str2);
        AbstractC93744aC.A0O(this.A02).flowAnnotate(jGenerateNewFlowId, "eligibility_hash", str3);
        AbstractC93744aC.A0O(this.A02).flowAnnotate(jGenerateNewFlowId, "detection_trigger", str4);
        AbstractC93744aC.A0O(this.A02).flowAnnotate(jGenerateNewFlowId, TraceFieldType.NetworkType, str5);
        AbstractC93744aC.A0O(this.A02).flowAnnotate(jGenerateNewFlowId, "network_sub_type", str6);
        return jGenerateNewFlowId;
    }

    public final void A02(long j, String str) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A02);
        if (!this.A01) {
            j = this.A00;
        }
        userFlowLoggerA0O.flowMarkPoint(j, str);
    }

    public final void A03(long j, String str, String str2) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A02);
        long j2 = j;
        if (!this.A01) {
            j2 = this.A00;
        }
        userFlowLoggerA0O.flowMarkPoint(j2, str, str2);
        UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(this.A02);
        if (!this.A01) {
            j = this.A00;
        }
        userFlowLoggerA0O2.flowEndSuccess(j);
        this.A00 = 0L;
    }

    public final void A04(long j, String str, String str2) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A02);
        if (!this.A01) {
            j = this.A00;
        }
        userFlowLoggerA0O.flowEndFail(j, str, str2);
        this.A00 = 0L;
    }

    public final void A05(String str, long j) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A02);
        long j2 = j;
        if (!this.A01) {
            j2 = this.A00;
        }
        userFlowLoggerA0O.flowMarkPoint(j2, str);
        UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(this.A02);
        if (!this.A01) {
            j = this.A00;
        }
        userFlowLoggerA0O2.flowEndSuccess(j);
        this.A00 = 0L;
    }
}
