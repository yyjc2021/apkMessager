package p000X;

import java.util.Map;

/* loaded from: classes6.dex */
public final class BQ7 extends C0JW {
    public int A00;
    public int A01;
    public Map A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQ7) {
                BQ7 bq7 = (BQ7) obj;
                if (!C24750yX.areEqual(this.A02, bq7.A02) || this.A01 != bq7.A01 || this.A00 != bq7.A00 || this.A03 != bq7.A03 || this.A04 != bq7.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((((C18N.A06(this.A02) + this.A01) * 31) + this.A00) * 31, this.A03), this.A04);
    }
}
