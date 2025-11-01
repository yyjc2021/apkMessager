package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.LqC */
/* loaded from: classes9.dex */
public final class C46101LqC extends C0JW {
    public final Integer A00;
    public final Integer A01;
    public final Integer A02;
    public final Long A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final Map A0A;
    public final boolean A0B;

    @NeverInline
    public C46101LqC(Integer num, Integer num2, Integer num3, Long l, String str, String str2, String str3, String str4, String str5, String str6, Map map, boolean z) {
        this.A0A = map;
        this.A0B = z;
        this.A06 = str;
        this.A03 = l;
        this.A07 = str2;
        this.A05 = str3;
        this.A01 = num;
        this.A02 = num2;
        this.A00 = num3;
        this.A08 = str4;
        this.A04 = str5;
        this.A09 = str6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46101LqC) {
                C46101LqC c46101LqC = (C46101LqC) obj;
                if (!C24750yX.areEqual(this.A0A, c46101LqC.A0A) || this.A0B != c46101LqC.A0B || !C24750yX.areEqual(this.A06, c46101LqC.A06) || !C24750yX.areEqual(this.A03, c46101LqC.A03) || !C24750yX.areEqual(this.A07, c46101LqC.A07) || !C24750yX.areEqual(this.A05, c46101LqC.A05) || !C24750yX.areEqual(this.A01, c46101LqC.A01) || !C24750yX.areEqual(this.A02, c46101LqC.A02) || !C24750yX.areEqual(this.A00, c46101LqC.A00) || !C24750yX.areEqual(this.A08, c46101LqC.A08) || !C24750yX.areEqual(this.A04, c46101LqC.A04) || !C24750yX.areEqual(this.A09, c46101LqC.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((AbstractC56782gY.A01(AnonymousClass001.A00(this.A0A) * 31, this.A0B) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A09)) * 31 * 31 * 31 * 31 * 31 * 31 * 31 * 31 * 31 * 31 * 31;
    }
}
