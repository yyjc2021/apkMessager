package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class GD2 {
    public final int A00;
    public final int A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;

    @NeverInline
    public GD2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2) {
        this.A00 = i;
        this.A02 = str;
        this.A01 = i2;
        this.A03 = str2;
        this.A04 = str3;
        this.A05 = str4;
        this.A06 = str5;
        this.A07 = str6;
        this.A08 = str7;
        this.A09 = str8;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GD2) {
                GD2 gd2 = (GD2) obj;
                if (this.A00 != gd2.A00 || !C24750yX.areEqual(this.A02, gd2.A02) || this.A01 != gd2.A01 || !C24750yX.areEqual(this.A03, gd2.A03) || !C24750yX.areEqual(this.A04, gd2.A04) || !C24750yX.areEqual(this.A05, gd2.A05) || !C24750yX.areEqual(this.A06, gd2.A06) || !C24750yX.areEqual(this.A07, gd2.A07) || !C24750yX.areEqual(this.A08, gd2.A08) || !C24750yX.areEqual(this.A09, gd2.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, (C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, ((C2N6.A04(this.A02, 961 + this.A00) * 31) + this.A01) * 31))) * 31) + 1237))));
    }
}
