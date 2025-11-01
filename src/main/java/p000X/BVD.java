package p000X;

/* loaded from: classes6.dex */
public final class BVD extends C0JW implements E6P {
    public final int A00;
    public final CJN A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public BVD(CJN cjn, String str, int i, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(cjn, 4);
        this.A03 = z;
        this.A02 = str;
        this.A04 = z2;
        this.A01 = cjn;
        this.A00 = i;
        this.A05 = z3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVD) {
                BVD bvd = (BVD) obj;
                if (this.A03 != bvd.A03 || !C24750yX.areEqual(this.A02, bvd.A02) || this.A04 != bvd.A04 || this.A01 != bvd.A01 || this.A00 != bvd.A00 || this.A05 != bvd.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A03(this.A01, AbstractC56782gY.A01((AbstractC93734aB.A06(this.A03) + C18P.A05(this.A02)) * 31, this.A04)) + this.A00) * 31, this.A05);
    }
}
