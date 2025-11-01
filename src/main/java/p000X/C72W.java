package p000X;

import java.util.List;

/* renamed from: X.72W, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72W extends C0JW implements InterfaceC21900AcK {
    public final int A00;
    public final Integer A01;
    public final Long A02;
    public final Long A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final List A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;

    public C72W(Integer num, Long l, Long l2, String str, String str2, String str3, String str4, List list, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.A0A = z;
        this.A0B = z2;
        this.A0C = z3;
        this.A06 = str;
        this.A07 = str2;
        this.A05 = str3;
        this.A04 = str4;
        this.A00 = i;
        this.A0D = z4;
        this.A0F = z5;
        this.A0E = z6;
        this.A0I = z7;
        this.A0H = z8;
        this.A0J = z9;
        this.A02 = l;
        this.A03 = l2;
        this.A0G = z10;
        this.A09 = z11;
        this.A01 = num;
        this.A08 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C72W) {
                C72W c72w = (C72W) obj;
                if (this.A0A != c72w.A0A || this.A0B != c72w.A0B || this.A0C != c72w.A0C || !C24750yX.areEqual(this.A06, c72w.A06) || !C24750yX.areEqual(this.A07, c72w.A07) || !C24750yX.areEqual(this.A05, c72w.A05) || !C24750yX.areEqual(this.A04, c72w.A04) || this.A00 != c72w.A00 || this.A0D != c72w.A0D || this.A0F != c72w.A0F || this.A0E != c72w.A0E || this.A0I != c72w.A0I || this.A0H != c72w.A0H || this.A0J != c72w.A0J || !C24750yX.areEqual(this.A02, c72w.A02) || !C24750yX.areEqual(this.A03, c72w.A03) || this.A0G != c72w.A0G || this.A09 != c72w.A09 || !C24750yX.areEqual(this.A01, c72w.A01) || !C24750yX.areEqual(this.A08, c72w.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A08, (AbstractC56782gY.A01(AbstractC56782gY.A01((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A0A), this.A0B), this.A0C) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A04)) * 31) + this.A00) * 31, this.A0D), this.A0F), this.A0E), this.A0I), this.A0H), this.A0J) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31, this.A0G), this.A09) + AbstractC93734aB.A02(this.A01)) * 31);
    }

    public C72W() {
        this(null, null, null, null, null, null, null, C17700kr.A00, 0, false, false, false, false, false, false, false, false, false, false, false);
    }
}
