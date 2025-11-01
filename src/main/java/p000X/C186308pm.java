package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8pm */
/* loaded from: classes5.dex */
public final class C186308pm extends C0JW {

    /* renamed from: $t */
    public final int f410$t;
    public final Object A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186308pm(int i) {
        this(null, 1, false, false, false, false, false, false, false, false, false, false);
        this.f410$t = i;
        this.f410$t = 1;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        switch (this.f410$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C186308pm)) {
                    return false;
                }
                C186308pm c186308pm = (C186308pm) obj;
                if (c186308pm.f410$t != 0 || !C24750yX.areEqual(this.A00, c186308pm.A00) || this.A04 != c186308pm.A04 || this.A06 != c186308pm.A06 || this.A09 != c186308pm.A09 || this.A08 != c186308pm.A08 || this.A01 != c186308pm.A01 || this.A05 != c186308pm.A05 || this.A07 != c186308pm.A07 || this.A0A != c186308pm.A0A || this.A02 != c186308pm.A02) {
                    return false;
                }
                z = this.A03;
                z2 = c186308pm.A03;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C186308pm)) {
                    return false;
                }
                C186308pm c186308pm2 = (C186308pm) obj;
                if (c186308pm2.f410$t != 1 || this.A01 != c186308pm2.A01 || this.A03 != c186308pm2.A03 || this.A04 != c186308pm2.A04 || this.A05 != c186308pm2.A05 || this.A07 != c186308pm2.A07 || this.A08 != c186308pm2.A08 || this.A09 != c186308pm2.A09 || !C24750yX.areEqual(this.A00, c186308pm2.A00) || this.A0A != c186308pm2.A0A || this.A02 != c186308pm2.A02) {
                    return false;
                }
                z = this.A06;
                z2 = c186308pm2.A06;
                break;
                break;
            default:
                return super.equals(obj);
        }
        return z == z2;
    }

    public int hashCode() {
        int iA01;
        boolean z;
        switch (this.f410$t) {
            case 0:
                Object obj = this.A00;
                iA01 = (((((((((((((((((((obj == null ? 0 : obj.hashCode()) * 31) + AbstractC56782gY.A02(this.A04)) * 31) + AbstractC56782gY.A02(this.A06)) * 31) + AbstractC56782gY.A02(this.A09)) * 31) + AbstractC56782gY.A02(this.A08)) * 31) + AbstractC56782gY.A02(this.A01)) * 31) + AbstractC56782gY.A02(this.A05)) * 31) + AbstractC56782gY.A02(this.A07)) * 31) + AbstractC56782gY.A02(this.A0A)) * 31) + AbstractC56782gY.A02(this.A02)) * 31;
                z = this.A03;
                break;
            case 1:
                iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A01), this.A03), this.A04), this.A05), this.A07), this.A08), this.A09) + AnonymousClass001.A00(this.A00)) * 31, this.A0A), this.A02);
                z = this.A06;
                break;
            default:
                return super.hashCode();
        }
        return iA01 + AbstractC56782gY.A02(z);
    }

    @NeverInline
    public C186308pm(Object obj, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.f410$t = i;
        this.A00 = obj;
        this.A04 = z;
        this.A06 = z2;
        this.A09 = z3;
        this.A08 = z4;
        this.A01 = z5;
        this.A05 = z6;
        this.A07 = z7;
        this.A0A = z8;
        this.A02 = z9;
        this.A03 = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186308pm(Boolean bool, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this(bool, 0, z, z2, z3, z4, z5, false, false, false, false, false);
        this.f410$t = 0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C186308pm(Integer num, int i, boolean z, boolean z2, boolean z3) {
        Integer num2 = num;
        boolean z4 = z3;
        boolean z5 = z2;
        boolean z6 = z;
        this.f410$t = 1;
        z6 = (i & 8) != 0 ? false : z6;
        z5 = (i & 16) != 0 ? false : z5;
        this((i & 128) != 0 ? null : num2, 1, false, false, (i & 64) != 0 ? false : z4, false, false, z6, z5, false, false, false);
    }
}
