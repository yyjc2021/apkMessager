package p000X;

/* renamed from: X.Ndj */
/* loaded from: classes9.dex */
public final class C48939Ndj implements OZV {
    public C57246SjY A00;
    public PN8 A01;

    @Override // p000X.OZV
    public final void DNb(PN9 pn9) {
        if (pn9 != null) {
            try {
                C51918PMz c51918PMzA00 = PNB.A00();
                c51918PMzA00.A0A(this.A01);
                c51918PMzA00.A08(pn9);
                this.A00.A00((PNB) c51918PMzA00.A04());
            } catch (Throwable th) {
                NQ8.A0B("BillingLogger", "Unable to log.", th);
            }
        }
    }

    @Override // p000X.OZV
    public final void DNo(PN9 pn9, int i) {
        try {
            C51916PMx c51916PMx = (C51916PMx) this.A01.A0J();
            c51916PMx.A09(i);
            this.A01 = (PN8) c51916PMx.A04();
            DNb(pn9);
        } catch (Throwable th) {
            NQ8.A0B("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // p000X.OZV
    public final void DNv(PN7 pn7) {
        if (pn7 != null) {
            try {
                C51918PMz c51918PMzA00 = PNB.A00();
                c51918PMzA00.A0A(this.A01);
                c51918PMzA00.A09(pn7);
                this.A00.A00((PNB) c51918PMzA00.A04());
            } catch (Throwable th) {
                NQ8.A0B("BillingLogger", "Unable to log.", th);
            }
        }
    }
}
