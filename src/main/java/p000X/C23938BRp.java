package p000X;

import java.util.List;

/* renamed from: X.BRp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23938BRp extends C0JW {
    public final int A00;
    public final E6D A01;
    public final BRU A02;
    public final InterfaceC21908AcS A03;
    public final String A04;
    public final String A05;
    public final List A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C23938BRp(E6D e6d, BRU bru, InterfaceC21908AcS interfaceC21908AcS, String str, String str2, List list, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A01 = e6d;
        this.A06 = list;
        this.A02 = bru;
        this.A03 = interfaceC21908AcS;
        this.A05 = str;
        this.A0C = z;
        this.A09 = z2;
        this.A00 = i;
        this.A0A = z3;
        this.A08 = z4;
        this.A04 = str2;
        this.A0B = z5;
        this.A07 = z6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23938BRp) {
                C23938BRp c23938BRp = (C23938BRp) obj;
                if (!C24750yX.areEqual(this.A01, c23938BRp.A01) || !C24750yX.areEqual(this.A06, c23938BRp.A06) || !C24750yX.areEqual(this.A02, c23938BRp.A02) || !C24750yX.areEqual(this.A03, c23938BRp.A03) || !C24750yX.areEqual(this.A05, c23938BRp.A05) || this.A0C != c23938BRp.A0C || this.A09 != c23938BRp.A09 || this.A00 != c23938BRp.A00 || this.A0A != c23938BRp.A0A || this.A08 != c23938BRp.A08 || !C24750yX.areEqual(this.A04, c23938BRp.A04) || this.A0B != c23938BRp.A0B || this.A07 != c23938BRp.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01((((((AnonymousClass002.A03(this.A06, C18N.A06(this.A01)) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A05)) * 31, this.A0C), this.A09) + this.A00) * 31, this.A0A), this.A08) + AbstractC93734aB.A04(this.A04)) * 31, this.A0B), this.A07);
    }

    public C23938BRp() {
        this(DKE.A00, null, null, null, null, C17700kr.A00, 0, false, false, false, false, false, false);
    }
}
