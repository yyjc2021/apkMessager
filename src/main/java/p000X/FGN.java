package p000X;

/* loaded from: classes7.dex */
public final class FGN extends AbstractC32954Ffw {
    public BTK A00;
    public BTR A01;
    public AbstractC32584FQi A02;
    public Integer A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FGN) {
                FGN fgn = (FGN) obj;
                if (!C24750yX.areEqual(this.A07, fgn.A07) || this.A04 != fgn.A04 || !C24750yX.areEqual(this.A00, fgn.A00) || this.A03 != fgn.A03 || !C24750yX.areEqual(this.A02, fgn.A02) || !C24750yX.areEqual(this.A06, fgn.A06) || !C24750yX.areEqual(this.A05, fgn.A05) || !C24750yX.areEqual(this.A01, fgn.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A06, AnonymousClass002.A03(this.A02, (((((AbstractC93734aB.A03(this.A07) + AbstractC33491FqU.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC33490FqT.A00(this.A03)) * 31))) + AbstractC93734aB.A02(this.A01);
    }
}
