package p000X;

import java.util.Map;

/* renamed from: X.LqD */
/* loaded from: classes9.dex */
public final class C46102LqD extends C0JW {
    public int A00;
    public BTP A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public Integer A05;
    public String A06;
    public Map A07;
    public Map A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public C46102LqD() {
        Integer num = C0RG.A00;
        C08540Fu c08540FuA0E = C05A.A0E();
        Integer num2 = C0RG.A0N;
        BTP btp = new BTP(EnumC46581MGk.A0A, C0RG.A01);
        C18O.A1N(num, 1, c08540FuA0E);
        AbstractC22360AkL.A1Q(c08540FuA0E, num2);
        this.A04 = num;
        this.A02 = num;
        this.A05 = num;
        this.A09 = false;
        this.A08 = c08540FuA0E;
        this.A0B = false;
        this.A07 = c08540FuA0E;
        this.A03 = num2;
        this.A00 = 0;
        this.A01 = btp;
        this.A0A = false;
        this.A06 = null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46102LqD) {
                C46102LqD c46102LqD = (C46102LqD) obj;
                if (this.A04 != c46102LqD.A04 || this.A02 != c46102LqD.A02 || this.A05 != c46102LqD.A05 || this.A09 != c46102LqD.A09 || !C24750yX.areEqual(this.A08, c46102LqD.A08) || this.A0B != c46102LqD.A0B || !C24750yX.areEqual(this.A07, c46102LqD.A07) || this.A03 != c46102LqD.A03 || this.A00 != c46102LqD.A00 || !C24750yX.areEqual(this.A01, c46102LqD.A01) || this.A0A != c46102LqD.A0A || !C24750yX.areEqual(this.A06, c46102LqD.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A04.intValue();
        switch (iIntValue) {
            case 1:
                str = "CVV_VERIFIED";
                break;
            case 2:
                str = "VAULT_VERIFIED";
                break;
            case 3:
                str = "PASSKEY_VERIFIED";
                break;
            default:
                str = "NOT_VERIFIED";
                break;
        }
        int iHashCode = (str.hashCode() + iIntValue) * 31;
        Integer num = this.A02;
        int iA0A = AbstractC36440HSv.A0A(num, AbstractC26230CZm.A00(num), iHashCode);
        Integer num2 = this.A05;
        int iA03 = AnonymousClass002.A03(this.A07, AbstractC56782gY.A01(AnonymousClass002.A03(this.A08, AbstractC56782gY.A01(AbstractC36440HSv.A0A(num2, AbstractC26230CZm.A00(num2), iA0A), this.A09)), this.A0B));
        Integer num3 = this.A03;
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, (AbstractC36440HSv.A0A(num3, AbstractC47068Mbm.A00(num3), iA03) + this.A00) * 31), this.A0A) + C18P.A05(this.A06);
    }
}
