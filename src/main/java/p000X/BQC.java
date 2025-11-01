package p000X;

/* loaded from: classes6.dex */
public final class BQC extends C0JW {
    public float A00;
    public float A01;
    public float A02;
    public EnumC25888CIi A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQC) {
                BQC bqc = (BQC) obj;
                if (this.A03 != bqc.A03 || Float.compare(this.A02, bqc.A02) != 0 || Float.compare(this.A01, bqc.A01) != 0 || Float.compare(this.A00, bqc.A00) != 0 || this.A05 != bqc.A05 || this.A04 != bqc.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A06(this.A03), this.A02), this.A01), this.A00), this.A05), this.A04);
    }
}
