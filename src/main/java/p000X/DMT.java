package p000X;

/* loaded from: classes6.dex */
public final class DMT implements U9X {
    public Long A00;
    public final C273418w A01 = AbstractC22354AkF.A0B();

    public static final void A00(DMT dmt, String str) {
        Long l = dmt.A00;
        if (l != null) {
            long jLongValue = l.longValue();
            C0M4 c0m4 = dmt.A01.A00;
            AbstractC22355AkG.A0b(c0m4).flowAnnotateWithCrucialData(jLongValue, "FAILURE_REASON", str);
            AbstractC22355AkG.A0b(c0m4).flowEndFail(jLongValue, str, null);
            dmt.A00 = null;
        }
    }

    public final void A01(String str) {
        Long l = this.A00;
        if (l != null) {
            AbstractC22360AkL.A1C(this.A01, str, l.longValue());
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
        A01(str);
    }
}
