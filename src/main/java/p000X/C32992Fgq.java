package p000X;

/* renamed from: X.Fgq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32992Fgq {
    public FMO A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32992Fgq) {
                C32992Fgq c32992Fgq = (C32992Fgq) obj;
                if (!C24750yX.areEqual(this.A02, c32992Fgq.A02) || !C24750yX.areEqual(this.A03, c32992Fgq.A03) || !C24750yX.areEqual(this.A04, c32992Fgq.A04) || !C24750yX.areEqual(this.A05, c32992Fgq.A05) || !C24750yX.areEqual(this.A01, c32992Fgq.A01) || !C24750yX.areEqual(this.A06, c32992Fgq.A06) || !C24750yX.areEqual(this.A07, c32992Fgq.A07) || this.A00 != c32992Fgq.A00 || !C24750yX.areEqual(this.A08, c32992Fgq.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, (C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A01, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A03(this.A02))))))) * 31) + AbstractC165647oU.A08(this.A00));
    }
}
