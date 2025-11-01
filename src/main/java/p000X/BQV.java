package p000X;

/* loaded from: classes6.dex */
public final class BQV extends C0JW {
    public C23956BSt A00;
    public C23924BRb A01;
    public D5Y A02;
    public C27636Cz3 A03;
    public C28552Dcg A04;
    public C22606AoP A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQV) {
                BQV bqv = (BQV) obj;
                if (!C24750yX.areEqual(this.A01, bqv.A01) || !C24750yX.areEqual(this.A05, bqv.A05) || !C24750yX.areEqual(this.A02, bqv.A02) || !C24750yX.areEqual(this.A03, bqv.A03) || this.A07 != bqv.A07 || !C24750yX.areEqual(this.A04, bqv.A04) || this.A09 != bqv.A09 || !C24750yX.areEqual(this.A00, bqv.A00) || this.A08 != bqv.A08 || this.A06 != bqv.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AbstractC56782gY.A01((AbstractC56782gY.A01((AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A05, C18N.A06(this.A01))) + AnonymousClass001.A00(this.A03)) * 31, this.A07) + AnonymousClass001.A00(this.A04)) * 31, this.A09) + AbstractC93734aB.A02(this.A00)) * 31, this.A08), this.A06);
    }
}
