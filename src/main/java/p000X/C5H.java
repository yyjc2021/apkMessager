package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class C5H extends AbstractC26046CPp {
    public int A00;
    public String A01;
    public List A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5H) {
                C5H c5h = (C5H) obj;
                if (!C24750yX.areEqual(this.A02, c5h.A02) || this.A00 != c5h.A00 || this.A04 != c5h.A04 || this.A03 != c5h.A03 || !C24750yX.areEqual(this.A01, c5h.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A01((C18N.A06(this.A02) + this.A00) * 31, this.A04), this.A03) + C18P.A05(this.A01);
    }
}
