package p000X;

/* renamed from: X.88g */
/* loaded from: classes5.dex */
public final class C88g extends C0JW {
    public final int A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public C88g(int i, boolean z, boolean z2, boolean z3) {
        this.A01 = z;
        this.A02 = z2;
        this.A00 = i;
        this.A03 = z3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C88g) {
                C88g c88g = (C88g) obj;
                if (this.A01 != c88g.A01 || this.A02 != c88g.A02 || this.A00 != c88g.A00 || this.A03 != c88g.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = AbstractC93734aB.A06(this.A01);
        int iA00 = AbstractC56782gY.A00();
        return ((((AbstractC56782gY.A01(((AbstractC56782gY.A01((((iA06 + iA00) * 31) + iA00) * 31, this.A02) * 31) + this.A00) * 31 * 31 * 31, this.A03) + iA00) * 31) + iA00) * 31) + iA00;
    }

    public C88g() {
        this(0, false, false, false);
    }
}
