package p000X;

/* loaded from: classes10.dex */
public final class P17 extends C0JW {
    public final long A00;
    public final C23953BSq A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final String A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public P17(C23953BSq c23953BSq, Integer num, Integer num2, Integer num3, String str, long j, boolean z, boolean z2, boolean z3) {
        this.A00 = j;
        this.A02 = num;
        this.A04 = num2;
        this.A03 = num3;
        this.A05 = str;
        this.A07 = z;
        this.A06 = z2;
        this.A08 = z3;
        this.A01 = c23953BSq;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P17) {
                P17 p17 = (P17) obj;
                if (this.A00 != p17.A00 || !C24750yX.areEqual(this.A02, p17.A02) || !C24750yX.areEqual(this.A04, p17.A04) || !C24750yX.areEqual(this.A03, p17.A03) || !C24750yX.areEqual(this.A05, p17.A05) || this.A07 != p17.A07 || this.A06 != p17.A06 || this.A08 != p17.A08 || !C24750yX.areEqual(this.A01, p17.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(((((((((C18O.A00(this.A00) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A05)) * 31, this.A07), this.A06), this.A08) + AbstractC93734aB.A02(this.A01);
    }
}
