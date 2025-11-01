package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9HU */
/* loaded from: classes5.dex */
public final class C9HU extends C0JW {
    public int A00;
    public Float A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public Integer A05;
    public Integer A06;

    public C9HU() {
        Integer num = C0RG.A01;
        Integer num2 = C0RG.A00;
        C18O.A1N(num, 1, num2);
        this.A02 = num;
        this.A05 = num;
        this.A03 = null;
        this.A04 = num2;
        this.A00 = 6;
        this.A01 = null;
        this.A06 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HU) {
                C9HU c9hu = (C9HU) obj;
                if (this.A02 != c9hu.A02 || this.A05 != c9hu.A05 || !C24750yX.areEqual(this.A03, c9hu.A03) || this.A04 != c9hu.A04 || this.A00 != c9hu.A00 || !C24750yX.areEqual(this.A01, c9hu.A01) || !C24750yX.areEqual(this.A06, c9hu.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        String str2;
        int iIntValue = this.A02.intValue();
        int iHashCode = ((1 != iIntValue ? "SQUARE" : "PORTRAIT").hashCode() + iIntValue) * 31;
        int iIntValue2 = this.A05.intValue();
        switch (iIntValue2) {
            case 1:
                str = "CENTER";
                break;
            case 2:
                str = "RIGHT";
                break;
            default:
                str = "LEFT";
                break;
        }
        int iA05 = (AbstractC93754aD.A05(str, iIntValue2, iHashCode) + AnonymousClass001.A00(this.A03)) * 31 * 31;
        int iIntValue3 = this.A04.intValue();
        switch (iIntValue3) {
            case 1:
                str2 = "FIXED";
                break;
            case 2:
                str2 = "FIXED_RATIO";
                break;
            default:
                str2 = "DEFAULT";
                break;
        }
        int iA052 = (((((AbstractC93754aD.A05(str2, iIntValue3, iA05) + this.A00) * 31 * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A06)) * 31 * 31;
        int iA00 = AbstractC56782gY.A00();
        return ((((iA052 + iA00) * 31 * 31 * 31) + iA00) * 31) + iA00;
    }
}
