package p000X;

/* renamed from: X.Cy6 */
/* loaded from: classes6.dex */
public final class C27585Cy6 {
    public Long A00;
    public final C273418w A01 = AbstractC22354AkF.A0B();

    public final void A00(Integer num) {
        C24750yX.A0G(num, 0);
        C0M4 c0m4 = this.A01.A00;
        long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(589052760);
        Long lValueOf = Long.valueOf(jGenerateNewFlowId);
        this.A00 = lValueOf;
        if (lValueOf != null) {
            AbstractC22355AkG.A1T(AbstractC22355AkG.A0b(c0m4), AbstractC26516Cep.A00(num), jGenerateNewFlowId, false);
        }
    }

    public final void A01(String str) {
        Long l = this.A00;
        if (l != null) {
            AbstractC22360AkL.A1C(this.A01, str, l.longValue());
        }
    }
}
