package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BQJ extends C0JW {
    public int A00;
    public List A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQJ) {
                BQJ bqj = (BQJ) obj;
                if (this.A03 != bqj.A03 || !C24750yX.areEqual(this.A01, bqj.A01) || this.A00 != bqj.A00 || this.A02 != bqj.A02 || this.A04 != bqj.A04 || this.A06 != bqj.A06 || this.A05 != bqj.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A01, AbstractC93734aB.A06(this.A03)) + this.A00) * 31, this.A02), this.A04), this.A06), this.A05);
    }
}
