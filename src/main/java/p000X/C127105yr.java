package p000X;

/* renamed from: X.5yr */
/* loaded from: classes4.dex */
public final class C127105yr extends C0JW {
    public final int A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public C127105yr(int i, boolean z, boolean z2, boolean z3) {
        this.A03 = z;
        this.A01 = z2;
        this.A00 = i;
        this.A02 = z3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C127105yr) {
                C127105yr c127105yr = (C127105yr) obj;
                if (this.A03 != c127105yr.A03 || this.A01 != c127105yr.A01 || this.A00 != c127105yr.A00 || this.A02 != c127105yr.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC93734aB.A06(this.A03), this.A01) + this.A00) * 31, this.A02);
    }
}
