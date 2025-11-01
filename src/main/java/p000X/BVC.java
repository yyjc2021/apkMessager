package p000X;

/* loaded from: classes6.dex */
public final class BVC extends C0JW implements E6P {
    public final BTL A00;
    public final E6P A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;

    public BVC(BTL btl, E6P e6p, String str, boolean z, boolean z2) {
        C24750yX.A0J(btl, e6p);
        this.A02 = str;
        this.A00 = btl;
        this.A01 = e6p;
        this.A04 = z;
        this.A03 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVC) {
                BVC bvc = (BVC) obj;
                if (!C24750yX.areEqual(this.A02, bvc.A02) || !C24750yX.areEqual(this.A00, bvc.A00) || !C24750yX.areEqual(this.A01, bvc.A01) || this.A04 != bvc.A04 || this.A03 != bvc.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A00, C18P.A05(this.A02) * 31)), this.A04), this.A03);
    }
}
