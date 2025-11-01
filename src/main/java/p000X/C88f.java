package p000X;

/* renamed from: X.88f, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C88f extends C0JW {
    public final int A00;
    public final Boolean A01;
    public final Float A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;

    public C88f(Boolean bool, Float f, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.A06 = z;
        this.A07 = z2;
        this.A08 = z3;
        this.A09 = z4;
        this.A0A = z5;
        this.A0B = z6;
        this.A01 = bool;
        this.A02 = f;
        this.A00 = -1;
        this.A04 = z7;
        this.A05 = z8;
        this.A03 = z9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C88f) {
                C88f c88f = (C88f) obj;
                if (this.A06 != c88f.A06 || this.A07 != c88f.A07 || this.A08 != c88f.A08 || this.A09 != c88f.A09 || this.A0A != c88f.A0A || this.A0B != c88f.A0B || !C24750yX.areEqual(this.A01, c88f.A01) || !C24750yX.areEqual(this.A02, c88f.A02) || this.A00 != c88f.A00 || this.A04 != c88f.A04 || this.A05 != c88f.A05 || this.A03 != c88f.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = AbstractC56782gY.A00();
        return (AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((((((AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(iA00 * 31, this.A06), this.A07), this.A08) * 31, this.A09), this.A0A) + iA00) * 31, this.A0B) + AnonymousClass001.A00(this.A01)) * 31) + iA00) * 31) + AnonymousClass001.A00(this.A02)) * 31 * 31) + this.A00) * 31 * 31) + iA00) * 31, this.A04), this.A05), this.A03) + iA00) * 31;
    }

    public C88f() {
        this(false, null, true, false, false, false, false, false, false, false, false);
    }
}
