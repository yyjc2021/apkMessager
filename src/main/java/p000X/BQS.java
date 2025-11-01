package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class BQS extends C0JW {
    public E6B A00;
    public C23924BRb A01;
    public E6D A02;
    public ThreadKey A03;
    public C22606AoP A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQS) {
                BQS bqs = (BQS) obj;
                if (!C24750yX.areEqual(this.A03, bqs.A03) || !C24750yX.areEqual(this.A02, bqs.A02) || !C24750yX.areEqual(this.A01, bqs.A01) || !C24750yX.areEqual(this.A00, bqs.A00) || this.A07 != bqs.A07 || !C24750yX.areEqual(this.A04, bqs.A04) || !C24750yX.areEqual(this.A05, bqs.A05) || this.A08 != bqs.A08 || this.A06 != bqs.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AnonymousClass002.A03(this.A04, AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, (AnonymousClass002.A03(this.A02, C18N.A06(this.A03)) + AnonymousClass001.A00(this.A01)) * 31), this.A07)) + AbstractC93734aB.A04(this.A05)) * 31, this.A08), this.A06);
    }
}
