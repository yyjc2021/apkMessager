package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.Cz1 */
/* loaded from: classes6.dex */
public final class C27634Cz1 {
    public Long A00;
    public final C273418w A01;
    public final long A02;
    public final long A03;

    public C27634Cz1() {
        C273418w c273418wA0B = AbstractC22354AkF.A0B();
        this.A01 = c273418wA0B;
        this.A03 = AbstractC93744aC.A0O(c273418wA0B).generateNewFlowId(231357905);
        this.A02 = AbstractC93744aC.A0O(this.A01).generateNewFlowId(231349475);
    }

    public final void A00(EnumC25999CMt enumC25999CMt, boolean z) {
        long j = z ? this.A02 : this.A03;
        this.A00 = Long.valueOf(j);
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A01);
        String string = enumC25999CMt.toString();
        AbstractC22359AkK.A1R(userFlowLoggerA0O, string, j);
        AbstractC93744aC.A0O(this.A01).flowAnnotateWithCrucialData(j, "ENTRY_POINT", string);
    }

    public final void A01(String str) {
        Long l = this.A00;
        if (l != null) {
            AbstractC93744aC.A0O(this.A01).flowMarkPoint(l.longValue(), str);
        }
    }

    public final void A02(String str, long j) {
        Long l = this.A00;
        if (l != null) {
            AbstractC93744aC.A0O(this.A01).flowAnnotate(l.longValue(), str, j);
        }
    }
}
