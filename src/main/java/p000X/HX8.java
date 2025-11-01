package p000X;

/* loaded from: classes8.dex */
public final class HX8 extends C0JW {
    public boolean A00;
    public final HX7 A01;
    public final JGI A02;
    public final Integer A03;
    public final Integer A04;
    public final Integer A05;
    public final boolean A06;
    public final boolean A07;

    public /* synthetic */ HX8(HX7 hx7, Integer num) {
        Integer num2 = C0RG.A00;
        Integer num3 = C0RG.A01;
        C24750yX.A0G(num2, 4);
        JGI jgi = new JGI();
        AbstractC22360AkL.A1O(num2, num3);
        C24750yX.A0G(num, 7);
        this.A06 = true;
        this.A04 = num2;
        this.A05 = num3;
        this.A01 = hx7;
        this.A02 = jgi;
        this.A03 = num;
        this.A00 = true;
        this.A07 = true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HX8) {
                HX8 hx8 = (HX8) obj;
                if (this.A06 != hx8.A06 || this.A04 != hx8.A04 || this.A05 != hx8.A05 || !C24750yX.areEqual(this.A01, hx8.A01) || !C24750yX.areEqual(this.A02, hx8.A02) || this.A03 != hx8.A03 || this.A00 != hx8.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = AbstractC93734aB.A06(this.A06);
        int iA00 = AbstractC56782gY.A00();
        int i = (iA06 + iA00) * 31;
        int iIntValue = this.A04.intValue();
        int iA05 = AbstractC93754aD.A05(1 != iIntValue ? "ViewPoint" : "Vista", iIntValue, i);
        int iIntValue2 = this.A05.intValue();
        int iA03 = AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, AbstractC93754aD.A05(1 != iIntValue2 ? "ViewPoint" : "Vista", iIntValue2, iA05)));
        int iIntValue3 = this.A03.intValue();
        return AbstractC56782gY.A01(AbstractC93754aD.A05(1 != iIntValue3 ? "Impression" : "VPV", iIntValue3, iA03), this.A00) + iA00;
    }
}
