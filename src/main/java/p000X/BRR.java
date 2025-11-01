package p000X;

import java.util.Map;

/* loaded from: classes6.dex */
public final class BRR extends C0JW {
    public C23962BSz A00;
    public BT1 A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public final EnumC46557MFk A0A;
    public final String A0B;
    public final Map A0C;
    public final boolean A0D;

    public BRR(C23962BSz c23962BSz, BT1 bt1, EnumC46557MFk enumC46557MFk, String str, String str2, String str3, Map map, boolean z) {
        C18P.A1I(str, enumC46557MFk);
        this.A07 = str;
        this.A0A = enumC46557MFk;
        this.A05 = str2;
        this.A0B = str3;
        this.A0C = map;
        this.A0D = z;
        this.A09 = null;
        this.A06 = null;
        this.A02 = null;
        this.A01 = bt1;
        this.A08 = null;
        this.A00 = c23962BSz;
        this.A03 = null;
        this.A04 = null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRR) {
                BRR brr = (BRR) obj;
                if (!C24750yX.areEqual(this.A07, brr.A07) || this.A0A != brr.A0A || !C24750yX.areEqual(this.A05, brr.A05) || !C24750yX.areEqual(this.A0B, brr.A0B) || !C24750yX.areEqual(this.A0C, brr.A0C) || this.A0D != brr.A0D || !C24750yX.areEqual(this.A09, brr.A09) || !C24750yX.areEqual(this.A06, brr.A06) || this.A02 != brr.A02 || !C24750yX.areEqual(this.A01, brr.A01) || !C24750yX.areEqual(this.A08, brr.A08) || !C24750yX.areEqual(this.A00, brr.A00) || !C24750yX.areEqual(this.A03, brr.A03) || !C24750yX.areEqual(this.A04, brr.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04;
        int iA01 = ((((AbstractC56782gY.A01((((((((AnonymousClass002.A03(this.A0A, AbstractC93734aB.A03(this.A07)) + C18P.A05(this.A05)) * 31) + AbstractC56782gY.A00()) * 31) + C18P.A05(this.A0B)) * 31) + AnonymousClass001.A00(this.A0C)) * 31, this.A0D) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A06)) * 31;
        Integer num = this.A02;
        if (num == null) {
            iA04 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "IMMEDIATE_WITH_TIME_PRORATION";
                    break;
                case 2:
                    str = "IMMEDIATE_AND_CHARGE_PRORATED_PRICE";
                    break;
                case 3:
                    str = "IMMEDIATE_WITHOUT_PRORATION";
                    break;
                case 4:
                    str = "DEFERRED";
                    break;
                case 5:
                    str = "IMMEDIATE_AND_CHARGE_FULL_PRICE";
                    break;
                default:
                    str = "UNKNOWN_SUBSCRIPTION_UPGRADE_DOWNGRADE_POLICY";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iIntValue);
        }
        return ((((((((((iA01 + iA04) * 31 * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A04);
    }
}
