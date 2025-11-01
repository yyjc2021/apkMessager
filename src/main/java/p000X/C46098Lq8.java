package p000X;

import java.util.Map;

/* renamed from: X.Lq8 */
/* loaded from: classes9.dex */
public final class C46098Lq8 extends C0JW {
    public int A00;
    public BTP A01;
    public Map A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public C46098Lq8() {
        BTP btp = new BTP(EnumC46581MGk.A07, C0RG.A01);
        C08540Fu c08540FuA0E = C05A.A0E();
        C24750yX.A0G(c08540FuA0E, 5);
        this.A06 = false;
        this.A05 = false;
        this.A00 = 0;
        this.A01 = btp;
        this.A02 = c08540FuA0E;
        this.A03 = false;
        this.A04 = false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46098Lq8) {
                C46098Lq8 c46098Lq8 = (C46098Lq8) obj;
                if (this.A06 != c46098Lq8.A06 || this.A05 != c46098Lq8.A05 || this.A00 != c46098Lq8.A00 || !C24750yX.areEqual(this.A01, c46098Lq8.A01) || !C24750yX.areEqual(this.A02, c46098Lq8.A02) || this.A03 != c46098Lq8.A03 || this.A04 != c46098Lq8.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, (AbstractC56782gY.A01(AbstractC93734aB.A06(this.A06), this.A05) + this.A00) * 31)), this.A03), this.A04);
    }
}
