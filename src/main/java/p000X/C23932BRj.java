package p000X;

/* renamed from: X.BRj */
/* loaded from: classes6.dex */
public final class C23932BRj extends C0JW {
    public final float A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public C23932BRj(String str, float f, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(str, 7);
        this.A06 = z;
        this.A03 = z2;
        this.A05 = z3;
        this.A04 = z4;
        this.A02 = z5;
        this.A00 = f;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23932BRj) {
                C23932BRj c23932BRj = (C23932BRj) obj;
                if (this.A06 != c23932BRj.A06 || this.A03 != c23932BRj.A03 || this.A05 != c23932BRj.A05 || this.A04 != c23932BRj.A04 || this.A02 != c23932BRj.A02 || Float.compare(this.A00, c23932BRj.A00) != 0 || !C24750yX.areEqual(this.A01, c23932BRj.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, C18N.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A06), this.A03), this.A05), this.A04), this.A02), this.A00));
    }

    public C23932BRj() {
        this("", 0.0f, true, false, false, false, true);
    }
}
