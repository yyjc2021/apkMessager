package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.CzE */
/* loaded from: classes6.dex */
public final class C27643CzE {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final C273418w A06;

    public C27643CzE() {
        C273418w c273418wA0B = AbstractC22354AkF.A0B();
        this.A06 = c273418wA0B;
        this.A02 = AbstractC93744aC.A0O(c273418wA0B).generateNewFlowId(231357972);
        this.A04 = AbstractC93744aC.A0O(this.A06).generateNewFlowId(231352473);
        AbstractC93744aC.A0O(this.A06).generateNewFlowId(231354341);
        this.A03 = AbstractC93744aC.A0O(this.A06).generateNewFlowId(231345238);
        this.A01 = AbstractC93744aC.A0O(this.A06).generateNewFlowId(231356786);
        this.A00 = AbstractC93744aC.A0O(this.A06).generateNewFlowId(231354207);
        this.A05 = AbstractC93744aC.A0O(this.A06).generateNewFlowId(231344991);
    }

    public final void A00(EnumC25999CMt enumC25999CMt) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A06);
        long j = this.A02;
        String string = enumC25999CMt.toString();
        AbstractC22355AkG.A1T(userFlowLoggerA0O, string, j, false);
        AbstractC93744aC.A0O(this.A06).flowAnnotateWithCrucialData(j, "ENTRY_POINT", string);
    }

    public final void A01(String str) {
        AbstractC93744aC.A0O(this.A06).flowMarkPoint(this.A02, str);
    }

    @NeverInline
    public final void A02(String str) {
        AbstractC93744aC.A0O(this.A06).flowMarkPoint(this.A00, str);
    }

    @NeverInline
    public final void A03(String str) {
        AbstractC93744aC.A0O(this.A06).flowMarkPoint(this.A01, str);
    }
}
