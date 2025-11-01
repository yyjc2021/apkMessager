package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class BRO extends C0JW {
    public EnumC28021Bz A00;
    public C74E A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    @NeverInline
    public static C2ON A00(BRO bro) {
        return AbstractC70593Md.A00(bro.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRO) {
                BRO bro = (BRO) obj;
                if (this.A00 != bro.A00 || this.A09 != bro.A09 || !C24750yX.areEqual(this.A07, bro.A07) || !C24750yX.areEqual(this.A06, bro.A06) || !C24750yX.areEqual(this.A05, bro.A05) || this.A08 != bro.A08 || !C24750yX.areEqual(this.A04, bro.A04) || this.A0B != bro.A0B || !C24750yX.areEqual(this.A02, bro.A02) || !C24750yX.areEqual(this.A03, bro.A03) || this.A01 != bro.A01 || this.A0A != bro.A0A) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A01, (((AbstractC56782gY.A01((AbstractC56782gY.A01((((((AbstractC56782gY.A01(AnonymousClass001.A00(this.A00) * 31, this.A09) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A05)) * 31, this.A08) + C18P.A05(this.A04)) * 31, this.A0B) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A03)) * 31), this.A0A);
    }
}
