package p000X;

import com.facebook.quicklog.reliability.CancelReason;

/* loaded from: classes7.dex */
public final class GE3 {
    public Long A00;
    public final C273418w A01 = AbstractC22354AkF.A0B();

    public void A00() {
        Long l = this.A00;
        if (l == null) {
            C18960nH.A0G("FrxReliabilityLogger", "flowid is null");
            return;
        }
        AbstractC93744aC.A0O(this.A01).flowEndSuccess(l.longValue());
        this.A00 = null;
    }

    public void A01() {
        Long l = this.A00;
        if (l == null) {
            C18960nH.A0G("FrxReliabilityLogger", "flowid is null");
            return;
        }
        AbstractC93744aC.A0O(this.A01).flowEndCancel(l.longValue(), CancelReason.USER_CANCELLED);
        this.A00 = null;
    }

    public void A02(int i, String str) {
        C24750yX.A0G(str, 1);
        C0M4 c0m4 = this.A01.A00;
        long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(i);
        Long lValueOf = Long.valueOf(jGenerateNewFlowId);
        this.A00 = lValueOf;
        if (lValueOf != null) {
            C18O.A1I(AbstractC22355AkG.A0b(c0m4), str, jGenerateNewFlowId, true);
        }
    }

    public void A03(String str) {
        Long l = this.A00;
        if (l == null) {
            C18960nH.A0G("FrxReliabilityLogger", "flowid is null");
        } else {
            AbstractC93744aC.A0O(this.A01).flowMarkPoint(l.longValue(), str);
        }
    }

    public void A04(String str, String str2) {
        Long l = this.A00;
        if (l == null) {
            C18960nH.A0G("FrxReliabilityLogger", "flowid is null");
        } else {
            AbstractC93744aC.A0O(this.A01).flowMarkError(l.longValue(), str, str2);
        }
    }
}
