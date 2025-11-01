package p000X;

/* renamed from: X.71B */
/* loaded from: classes4.dex */
public final class C71B extends C0JW {
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    public C71B(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A02 = z;
        this.A04 = z2;
        this.A03 = z3;
        this.A00 = z4;
        this.A01 = z5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C71B) {
                C71B c71b = (C71B) obj;
                if (this.A02 != c71b.A02 || this.A04 != c71b.A04 || this.A03 != c71b.A03 || this.A00 != c71b.A00 || this.A01 != c71b.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A04), this.A03), this.A00), this.A01);
    }

    public C71B() {
        this(false, false, false, false, false);
    }
}
