package p000X;

import java.util.Map;

/* renamed from: X.Lq7 */
/* loaded from: classes9.dex */
public final class C46097Lq7 extends C0JW {
    public BTP A00;
    public String A01;
    public String A02;
    public Map A03;
    public Map A04;
    public boolean A05;
    public boolean A06;

    public C46097Lq7() {
        C08540Fu c08540FuA0E = C05A.A0E();
        BTP btp = new BTP(EnumC46581MGk.A03, C0RG.A00);
        C24750yX.A0G(c08540FuA0E, 1);
        this.A03 = c08540FuA0E;
        this.A05 = false;
        this.A06 = false;
        this.A04 = c08540FuA0E;
        this.A02 = null;
        this.A01 = null;
        this.A00 = btp;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46097Lq7) {
                C46097Lq7 c46097Lq7 = (C46097Lq7) obj;
                if (!C24750yX.areEqual(this.A03, c46097Lq7.A03) || this.A05 != c46097Lq7.A05 || this.A06 != c46097Lq7.A06 || !C24750yX.areEqual(this.A04, c46097Lq7.A04) || !C24750yX.areEqual(this.A02, c46097Lq7.A02) || !C24750yX.areEqual(this.A01, c46097Lq7.A01) || !C24750yX.areEqual(this.A00, c46097Lq7.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, (((AnonymousClass002.A03(this.A04, AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A06(this.A03), this.A05), this.A06)) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A01)) * 31);
    }
}
