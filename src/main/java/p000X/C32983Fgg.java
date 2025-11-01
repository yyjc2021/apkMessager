package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Fgg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32983Fgg {
    public int A00;
    public ImmutableList A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32983Fgg) {
                C32983Fgg c32983Fgg = (C32983Fgg) obj;
                if (this.A02 != c32983Fgg.A02 || this.A03 != c32983Fgg.A03 || this.A04 != c32983Fgg.A04 || this.A05 != c32983Fgg.A05 || !C24750yX.areEqual(this.A01, c32983Fgg.A01) || this.A00 != c32983Fgg.A00 || this.A06 != c32983Fgg.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02((((C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A05(this.A02), this.A03), this.A04), this.A05)) * 31) + 1231) * 31 * 31) + this.A00, this.A06);
    }
}
