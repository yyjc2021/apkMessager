package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P18 extends C0JW {
    public C31771EsO A00;
    public Integer A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public P18() {
        C31771EsO c31771EsO = new C31771EsO(15, false);
        this.A09 = true;
        this.A03 = false;
        this.A04 = false;
        this.A06 = true;
        this.A02 = false;
        this.A05 = false;
        this.A07 = false;
        this.A00 = c31771EsO;
        this.A08 = false;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P18) {
                P18 p18 = (P18) obj;
                if (this.A09 != p18.A09 || this.A03 != p18.A03 || this.A04 != p18.A04 || this.A06 != p18.A06 || this.A02 != p18.A02 || this.A05 != p18.A05 || this.A07 != p18.A07 || !C24750yX.areEqual(this.A00, p18.A00) || this.A08 != p18.A08 || !C24750yX.areEqual(this.A01, p18.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A02(this.A09) * 31, this.A03), this.A04), this.A06), this.A02), this.A05), this.A07)), this.A08) + AnonymousClass001.A00(this.A01);
    }
}
