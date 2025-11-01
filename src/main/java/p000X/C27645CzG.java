package p000X;

import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.CzG */
/* loaded from: classes6.dex */
public final class C27645CzG {
    public final long A00;
    public final C273418w A01;

    public C27645CzG() {
        C273418w c273418wA0B = AbstractC22354AkF.A0B();
        this.A01 = c273418wA0B;
        this.A00 = AbstractC93744aC.A0O(c273418wA0B).generateNewFlowId(231352603);
    }

    public final void A00(String str) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A01);
        long j = this.A00;
        userFlowLoggerA0O.flowAnnotate(j, "RISK_GROUP", str);
        AbstractC93744aC.A0O(this.A01).flowAnnotate(j, "END_REASON", "SKIP");
        AbstractC93744aC.A0O(this.A01).flowEndFail(j, "SKIP", null);
    }

    public final void A01(String str) {
        AbstractC93744aC.A0O(this.A01).flowMarkPoint(this.A00, str);
    }

    public final void A02(String str) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A01);
        long j = this.A00;
        AbstractC22359AkK.A1R(userFlowLoggerA0O, EnumC25999CMt.A0P.toString(), j);
        AbstractC93744aC.A0O(this.A01).flowAnnotate(j, "RISK_GROUP", str);
    }

    public final void A03(String str, String str2) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A01);
        long j = this.A00;
        userFlowLoggerA0O.flowAnnotate(j, "RISK_GROUP", str);
        AbstractC93744aC.A0O(this.A01).flowAnnotate(j, "END_REASON", str2);
        AbstractC93744aC.A0O(this.A01).flowEndCancel(j, CancelReason.USER_CANCELLED);
    }

    public final void A04(String str, String str2) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A01);
        long j = this.A00;
        userFlowLoggerA0O.flowAnnotate(j, "RISK_GROUP", str);
        AbstractC93744aC.A0O(this.A01).flowAnnotate(j, "SUCCESS_REASON", str2);
        AbstractC93744aC.A0O(this.A01).flowEndSuccess(j);
    }
}
