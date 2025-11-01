package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.Cy0 */
/* loaded from: classes6.dex */
public final class C27582Cy0 {
    public final long A00;
    public final C273418w A01;

    public C27582Cy0() {
        C273418w c273418wA0B = AbstractC22354AkF.A0B();
        this.A01 = c273418wA0B;
        this.A00 = AbstractC93744aC.A0O(c273418wA0B).generateNewFlowId(231344991);
    }

    public final void A00(String str) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A01);
        long j = this.A00;
        AbstractC22359AkK.A1R(userFlowLoggerA0O, "PUSH_NOTIFICATION", j);
        AbstractC93744aC.A0O(this.A01).flowMarkPoint(j, str);
        AbstractC93744aC.A0O(this.A01).flowEndSuccess(j);
    }

    public final void A01(String str) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A01);
        long j = this.A00;
        AbstractC22359AkK.A1R(userFlowLoggerA0O, "PUSH_NOTIFICATION", j);
        AbstractC93744aC.A0O(this.A01).flowMarkPoint(j, str);
    }
}
