package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.LqA */
/* loaded from: classes9.dex */
public final class C46099LqA extends C0JW {
    public final int A00;
    public final MKD A01;
    public final MFW A02;
    public final FKJ A03;
    public final Integer A04;
    public final Integer A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;

    @NeverInline
    public C46099LqA(MKD mkd, MFW mfw, FKJ fkj, Integer num, Integer num2, String str, String str2, String str3, String str4, int i) {
        this.A09 = str;
        this.A00 = i;
        this.A07 = str2;
        this.A04 = num;
        this.A06 = str3;
        this.A01 = mkd;
        this.A05 = num2;
        this.A08 = str4;
        this.A03 = fkj;
        this.A02 = mfw;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46099LqA) {
                C46099LqA c46099LqA = (C46099LqA) obj;
                if (!C24750yX.areEqual(this.A09, c46099LqA.A09) || this.A00 != c46099LqA.A00 || !C24750yX.areEqual(this.A07, c46099LqA.A07) || !C24750yX.areEqual(this.A04, c46099LqA.A04) || !C24750yX.areEqual(this.A06, c46099LqA.A06) || this.A01 != c46099LqA.A01 || !C24750yX.areEqual(this.A05, c46099LqA.A05) || !C24750yX.areEqual(this.A08, c46099LqA.A08) || this.A03 != c46099LqA.A03 || this.A02 != c46099LqA.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((AnonymousClass001.A04(this.A07, (AbstractC93734aB.A03(this.A09) + this.A00) * 31) + AnonymousClass001.A00(this.A04)) * 31) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A02);
    }
}
