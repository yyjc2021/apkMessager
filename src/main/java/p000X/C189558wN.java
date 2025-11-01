package p000X;

/* renamed from: X.8wN */
/* loaded from: classes5.dex */
public final class C189558wN extends C0JW {
    public final int A00;
    public final Integer A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public C189558wN(Integer num, String str, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(num, 6);
        this.A02 = str;
        this.A04 = z;
        this.A06 = z2;
        this.A00 = i;
        this.A05 = z3;
        this.A01 = num;
        this.A03 = z4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189558wN) {
                C189558wN c189558wN = (C189558wN) obj;
                if (!C24750yX.areEqual(this.A02, c189558wN.A02) || this.A04 != c189558wN.A04 || this.A06 != c189558wN.A06 || this.A00 != c189558wN.A00 || this.A05 != c189558wN.A05 || this.A01 != c189558wN.A01 || this.A03 != c189558wN.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA01 = AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(C18P.A05(this.A02) * 31, this.A04), this.A06) + this.A00) * 31, this.A05);
        int iIntValue = this.A01.intValue();
        switch (iIntValue) {
            case 1:
                str = "CENTER";
                break;
            case 2:
                str = "BOTTOM";
                break;
            default:
                str = "TOP";
                break;
        }
        return AbstractC93734aB.A00(AbstractC93754aD.A05(str, iIntValue, iA01), this.A03);
    }
}
