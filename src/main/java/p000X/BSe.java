package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* loaded from: classes6.dex */
public final class BSe extends C0JW {
    public final int A00;
    public final int A01;
    public final EnumC25914CJm A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final int A0B;
    public final Integer A0C;

    static {
        new BSe(EnumC25914CJm.A04, C0RG.A00, "", "", "", "", "", "", "", 0, 5, 0, false);
    }

    public BSe(EnumC25914CJm enumC25914CJm, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, int i3, boolean z) {
        C24750yX.A0G(num, 7);
        this.A02 = enumC25914CJm;
        this.A09 = str;
        this.A05 = str2;
        this.A08 = str3;
        this.A00 = i;
        this.A01 = i2;
        this.A0C = num;
        this.A0B = i3;
        this.A0A = z;
        this.A03 = str4;
        this.A04 = str5;
        this.A07 = str6;
        this.A06 = str7;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSe) {
                BSe bSe = (BSe) obj;
                if (this.A02 != bSe.A02 || !C24750yX.areEqual(this.A09, bSe.A09) || !C24750yX.areEqual(this.A05, bSe.A05) || !C24750yX.areEqual(this.A08, bSe.A08) || this.A00 != bSe.A00 || this.A01 != bSe.A01 || this.A0C != bSe.A0C || this.A0B != bSe.A0B || this.A0A != bSe.A0A || !C24750yX.areEqual(this.A03, bSe.A03) || !C24750yX.areEqual(this.A04, bSe.A04) || !C24750yX.areEqual(this.A07, bSe.A07) || !C24750yX.areEqual(this.A06, bSe.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04 = (((AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A09, C18N.A06(this.A02)))) + this.A00) * 31) + this.A01) * 31;
        int iIntValue = this.A0C.intValue();
        switch (iIntValue) {
            case 1:
                str = "DONE";
                break;
            case 2:
                str = "IN_PROGRESS";
                break;
            case 3:
                str = "NOT_STARTED";
                break;
            default:
                str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                break;
        }
        return AbstractC93734aB.A05(this.A06, AnonymousClass001.A04(this.A07, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A03, AbstractC56782gY.A01((AbstractC93754aD.A05(str, iIntValue, iA04) + this.A0B) * 31, this.A0A)))));
    }

    public BSe() {
        this(EnumC25914CJm.A04, C0RG.A00, "", "", "", "", "", "", "", 0, 5, 0, false);
    }
}
