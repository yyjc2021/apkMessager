package p000X;

import android.net.Uri;

/* loaded from: classes6.dex */
public final class BQP extends C0JW {
    public int A00;
    public int A01;
    public long A02;
    public Uri A03;
    public Integer A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQP) {
                BQP bqp = (BQP) obj;
                if (!C24750yX.areEqual(this.A05, bqp.A05) || !C24750yX.areEqual(this.A03, bqp.A03) || this.A01 != bqp.A01 || this.A00 != bqp.A00 || this.A04 != bqp.A04 || this.A07 != bqp.A07 || this.A02 != bqp.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (((((AbstractC93734aB.A03(this.A05) + AnonymousClass001.A00(this.A03)) * 31) + this.A01) * 31) + this.A00) * 31;
        int iIntValue = this.A04.intValue();
        return AbstractC56782gY.A01(AbstractC93754aD.A05(1 != iIntValue ? "PHOTO" : "VIDEO", iIntValue, iA03), this.A07) + C18O.A00(this.A02);
    }
}
