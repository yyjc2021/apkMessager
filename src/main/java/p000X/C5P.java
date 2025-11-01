package p000X;

/* loaded from: classes6.dex */
public final class C5P extends AbstractC26048CPr {
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5P) {
                C5P c5p = (C5P) obj;
                if (!C24750yX.areEqual(this.A00, c5p.A00) || !C24750yX.areEqual(this.A01, c5p.A01) || !C24750yX.areEqual(this.A02, c5p.A02) || this.A03 != c5p.A03 || this.A04 != c5p.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)) + C18P.A05(this.A02)) * 31, this.A03), this.A04);
    }
}
