package p000X;

/* renamed from: X.J8m */
/* loaded from: classes8.dex */
public final class C40291J8m {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40291J8m) {
                C40291J8m c40291J8m = (C40291J8m) obj;
                if (this.A02 != c40291J8m.A02 || this.A08 != c40291J8m.A08 || !C24750yX.areEqual(this.A05, c40291J8m.A05) || !C24750yX.areEqual(this.A06, c40291J8m.A06) || !C24750yX.areEqual(this.A07, c40291J8m.A07) || this.A03 != c40291J8m.A03 || this.A00 != c40291J8m.A00 || this.A01 != c40291J8m.A01 || this.A04 != c40291J8m.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC36440HSv.A05(AbstractC36440HSv.A05((C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A02(this.A02 + 31, this.A08)))) * 31) + this.A03, this.A00), this.A01) * 31) + this.A04;
    }
}
