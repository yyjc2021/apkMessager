package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class JYM {
    public final double A00;
    public final double A01;
    public final double A02;
    public final double A03;
    public final int A04;
    public final int A05;
    public final ImmutableList A06;
    public final ImmutableList A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final boolean A0B;

    public JYM(ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, double d, double d2, double d3, double d4, int i, int i2, boolean z) {
        this.A00 = d;
        this.A01 = d2;
        this.A04 = i;
        C2N6.A07(str, "mapAddress");
        this.A08 = str;
        this.A0B = z;
        this.A02 = d3;
        this.A03 = d4;
        C2N6.A07(immutableList, "pointOfInterestViewModels");
        this.A06 = immutableList;
        this.A05 = i2;
        this.A09 = str2;
        C2N6.A07(immutableList2, "sharerViewModels");
        this.A07 = immutableList2;
        C2N6.A07(str3, "userId");
        this.A0A = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JYM) {
                JYM jym = (JYM) obj;
                if (this.A00 != jym.A00 || this.A01 != jym.A01 || this.A04 != jym.A04 || !C24750yX.areEqual(this.A08, jym.A08) || this.A0B != jym.A0B || this.A02 != jym.A02 || this.A03 != jym.A03 || !C24750yX.areEqual(this.A06, jym.A06) || this.A05 != jym.A05 || !C24750yX.areEqual(this.A09, jym.A09) || !C24750yX.areEqual(this.A07, jym.A07) || !C24750yX.areEqual(this.A0A, jym.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, C2N6.A04(this.A07, C2N6.A04(this.A09, (C2N6.A04(this.A06, C2N6.A00(this.A03, C2N6.A00(this.A02, C2N6.A02(C2N6.A04(this.A08, (C2N6.A00(this.A01, C18O.A00(Double.doubleToLongBits(this.A00)) + 31) * 31) + this.A04), this.A0B)))) * 31) + this.A05)));
    }
}
