package p000X;

import java.util.List;

/* loaded from: classes7.dex */
public final class FGP extends AbstractC32954Ffw {
    public BTK A00;
    public BTR A01;
    public BT1 A02;
    public AbstractC32584FQi A03;
    public Integer A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public List A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FGP) {
                FGP fgp = (FGP) obj;
                if (!C24750yX.areEqual(this.A09, fgp.A09) || this.A05 != fgp.A05 || !C24750yX.areEqual(this.A00, fgp.A00) || this.A04 != fgp.A04 || !C24750yX.areEqual(this.A03, fgp.A03) || !C24750yX.areEqual(this.A08, fgp.A08) || !C24750yX.areEqual(this.A07, fgp.A07) || !C24750yX.areEqual(this.A02, fgp.A02) || !C24750yX.areEqual(this.A0A, fgp.A0A) || !C24750yX.areEqual(this.A01, fgp.A01) || !C24750yX.areEqual(this.A06, fgp.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A06, (AnonymousClass002.A03(this.A0A, (AnonymousClass001.A04(this.A07, AnonymousClass001.A04(this.A08, AnonymousClass002.A03(this.A03, (((((AbstractC93734aB.A03(this.A09) + AbstractC33491FqU.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC33490FqT.A00(this.A04)) * 31))) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A01)) * 31);
    }
}
