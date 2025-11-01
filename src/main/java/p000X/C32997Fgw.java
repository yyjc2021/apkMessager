package p000X;

/* renamed from: X.Fgw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32997Fgw {
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32997Fgw) {
                C32997Fgw c32997Fgw = (C32997Fgw) obj;
                if (!C24750yX.areEqual(this.A02, c32997Fgw.A02) || !C24750yX.areEqual(this.A03, c32997Fgw.A03) || !C24750yX.areEqual(this.A04, c32997Fgw.A04) || !C24750yX.areEqual(this.A05, c32997Fgw.A05) || !C24750yX.areEqual(this.A06, c32997Fgw.A06) || !C24750yX.areEqual(this.A07, c32997Fgw.A07) || !C24750yX.areEqual(this.A08, c32997Fgw.A08) || !C24750yX.areEqual(this.A09, c32997Fgw.A09) || !C24750yX.areEqual(this.A0A, c32997Fgw.A0A) || !C24750yX.areEqual(this.A0B, c32997Fgw.A0B) || !C24750yX.areEqual(this.A0C, c32997Fgw.A0C) || this.A00 != c32997Fgw.A00 || this.A01 != c32997Fgw.A01 || !C24750yX.areEqual(this.A0D, c32997Fgw.A0D)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0D, (((C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A03(this.A02))))))))))) * 31) + this.A00) * 31) + this.A01);
    }
}
