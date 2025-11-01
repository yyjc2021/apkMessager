package p000X;

/* renamed from: X.72C, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72C extends C0JW implements InterfaceC21900AcK {
    public final String A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C72C(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.A01 = z;
        this.A04 = z2;
        this.A05 = z3;
        this.A07 = z4;
        this.A02 = z5;
        this.A00 = str;
        this.A06 = z6;
        this.A03 = z7;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C72C) {
                C72C c72c = (C72C) obj;
                if (this.A01 != c72c.A01 || this.A04 != c72c.A04 || this.A05 != c72c.A05 || this.A07 != c72c.A07 || this.A02 != c72c.A02 || !C24750yX.areEqual(this.A00, c72c.A00) || this.A06 != c72c.A06 || this.A03 != c72c.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A01), this.A04), this.A05), this.A07), this.A02) + C18P.A05(this.A00)) * 31, this.A06), this.A03);
    }
}
