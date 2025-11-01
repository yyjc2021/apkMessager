package p000X;

/* renamed from: X.FgO */
/* loaded from: classes7.dex */
public final class C32972FgO {
    public C02P A00;
    public C0M4 A01;
    public C0M4 A02;

    public long A00() {
        long jAxM = C18N.A0Q(this.A02).AxM(C1DM.A2K, -1L);
        return (this.A00 == C02P.A0X || jAxM == -1) ? Math.max(((GE5) this.A01.get()).A00(AbstractC101554oX.A03), jAxM) : jAxM;
    }

    public void A01(long j) {
        C48c c48cA0V;
        if (this.A00 != C02P.A0X) {
            c48cA0V = C18P.A0V(this.A02);
            c48cA0V.CkB(C1DM.A2K, j);
        } else {
            ((GE5) this.A01.get()).A03(AbstractC101554oX.A03, Long.toString(j));
            c48cA0V = C18P.A0V(this.A02);
            c48cA0V.Co4(C1DM.A2K);
        }
        c48cA0V.commit();
    }
}
