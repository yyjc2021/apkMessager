package p000X;

/* renamed from: X.Lq3, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46094Lq3 extends C0JW {
    public boolean A04 = false;
    public String A01 = null;
    public String A00 = null;
    public String A02 = null;
    public boolean A03 = false;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46094Lq3) {
                C46094Lq3 c46094Lq3 = (C46094Lq3) obj;
                if (this.A04 != c46094Lq3.A04 || !C24750yX.areEqual(this.A01, c46094Lq3.A01) || !C24750yX.areEqual(this.A00, c46094Lq3.A00) || !C24750yX.areEqual(this.A02, c46094Lq3.A02) || this.A03 != c46094Lq3.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((((AbstractC93734aB.A06(this.A04) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A04(this.A02)) * 31, this.A03);
    }
}
