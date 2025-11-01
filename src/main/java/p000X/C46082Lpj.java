package p000X;

/* renamed from: X.Lpj */
/* loaded from: classes9.dex */
public final class C46082Lpj extends C0JW {
    public int A00;
    public int A01;
    public MHL A02;
    public MHL A03;
    public MHL A04;
    public C194979Hm A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46082Lpj) {
                C46082Lpj c46082Lpj = (C46082Lpj) obj;
                if (this.A02 != c46082Lpj.A02 || this.A04 != c46082Lpj.A04 || this.A03 != c46082Lpj.A03 || this.A06 != c46082Lpj.A06 || this.A08 != c46082Lpj.A08 || this.A07 != c46082Lpj.A07 || this.A09 != c46082Lpj.A09 || !C24750yX.areEqual(this.A05, c46082Lpj.A05) || this.A01 != c46082Lpj.A01 || this.A00 != c46082Lpj.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A05, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A04, C18N.A06(this.A02))), this.A06), this.A08), this.A07), this.A09)) + this.A01) * 31) + this.A00;
    }
}
