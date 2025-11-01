package p000X;

/* renamed from: X.ErY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31733ErY extends C0JW {
    public Integer A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31733ErY) {
                C31733ErY c31733ErY = (C31733ErY) obj;
                if (!C24750yX.areEqual(this.A02, c31733ErY.A02) || !C24750yX.areEqual(this.A01, c31733ErY.A01) || !C24750yX.areEqual(this.A00, c31733ErY.A00) || this.A04 != c31733ErY.A04 || this.A05 != c31733ErY.A05 || this.A03 != c31733ErY.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A01(((((C18P.A05(this.A02) * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A02(this.A00)) * 31, this.A04), this.A05) + AbstractC56782gY.A02(this.A03);
    }
}
