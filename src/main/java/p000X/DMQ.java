package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;

/* loaded from: classes6.dex */
public final class DMQ implements U9X {
    public Long A00;
    public final C273418w A01 = AbstractC22354AkF.A0B();

    public final void A00(EnumC25999CMt enumC25999CMt) {
        C0M4 c0m4 = this.A01.A00;
        long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(231351966);
        Long lValueOf = Long.valueOf(jGenerateNewFlowId);
        this.A00 = lValueOf;
        if (lValueOf != null) {
            UserFlowLogger userFlowLoggerA0b = AbstractC22355AkG.A0b(c0m4);
            String string = enumC25999CMt.toString();
            AbstractC22359AkK.A1R(userFlowLoggerA0b, string, jGenerateNewFlowId);
            AbstractC22360AkL.A17(c0m4, string, jGenerateNewFlowId);
        }
    }

    @Override // p000X.U9X
    public void AV0(String str, String str2) {
        C24750yX.A0I(str, str2);
        Long l = this.A00;
        if (l != null) {
            AbstractC93744aC.A0O(this.A01).flowAnnotate(l.longValue(), str, str2);
        }
    }

    @Override // p000X.U9X
    public void AV3(String str) {
        C24750yX.A0G(str, 0);
        Long l = this.A00;
        if (l != null) {
            AbstractC22360AkL.A1C(this.A01, str, l.longValue());
        }
        Long l2 = this.A00;
        if (l2 != null) {
            AbstractC93744aC.A0O(this.A01).flowAnnotateWithCrucialData(l2.longValue(), "LAST_MARKER", str);
        }
    }
}
