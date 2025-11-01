package p000X;

/* loaded from: classes7.dex */
public final class FGO extends AbstractC32954Ffw {
    public BTK A00;
    public BT1 A01;
    public AbstractC32584FQi A02;
    public Boolean A03;
    public Integer A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FGO) {
                FGO fgo = (FGO) obj;
                if (!C24750yX.areEqual(this.A08, fgo.A08) || this.A05 != fgo.A05 || !C24750yX.areEqual(this.A00, fgo.A00) || this.A04 != fgo.A04 || !C24750yX.areEqual(this.A02, fgo.A02) || !C24750yX.areEqual(this.A07, fgo.A07) || !C24750yX.areEqual(this.A06, fgo.A06) || !C24750yX.areEqual(this.A01, fgo.A01) || !C24750yX.areEqual(this.A03, fgo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A07, AnonymousClass002.A03(this.A02, (((((AbstractC93734aB.A03(this.A08) + AbstractC33491FqU.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC33490FqT.A00(this.A04)) * 31))) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A03);
    }
}
