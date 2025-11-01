package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BRP extends C0JW {
    public final int A00;
    public final int A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final Long A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final List A0C;

    public BRP(Integer num, Integer num2, Integer num3, Long l, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, int i2) {
        C18P.A1I(num, num2);
        this.A04 = num;
        this.A02 = num2;
        this.A01 = i;
        this.A00 = i2;
        this.A0C = list;
        this.A06 = str;
        this.A08 = str2;
        this.A07 = str3;
        this.A09 = str4;
        this.A03 = num3;
        this.A05 = l;
        this.A0B = str5;
        this.A0A = str6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRP) {
                BRP brp = (BRP) obj;
                if (this.A04 != brp.A04 || this.A02 != brp.A02 || this.A01 != brp.A01 || this.A00 != brp.A00 || !C24750yX.areEqual(this.A0C, brp.A0C) || !C24750yX.areEqual(this.A06, brp.A06) || !C24750yX.areEqual(this.A08, brp.A08) || !C24750yX.areEqual(this.A07, brp.A07) || !C24750yX.areEqual(this.A09, brp.A09) || this.A03 != brp.A03 || !C24750yX.areEqual(this.A05, brp.A05) || !C24750yX.areEqual(this.A0B, brp.A0B) || !C24750yX.areEqual(this.A0A, brp.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        Integer num = this.A04;
        int iA03 = C18Q.A03(num, AbstractC26315CbO.A00(num)) * 31;
        int iIntValue = this.A02.intValue();
        switch (iIntValue) {
            case 1:
                str = "MEDIUM";
                break;
            case 2:
                str = "LARGE";
                break;
            default:
                str = "SMALL";
                break;
        }
        int iA05 = (((((((((((((AbstractC93754aD.A05(str, iIntValue, iA03) + this.A01) * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A09)) * 31;
        Integer num2 = this.A03;
        return ((((((iA05 + (num2 == null ? 0 : (-543478301) + num2.intValue())) * 31) + AnonymousClass001.A00(this.A05)) * 31) + C18P.A05(this.A0B)) * 31) + AbstractC93734aB.A04(this.A0A);
    }
}
