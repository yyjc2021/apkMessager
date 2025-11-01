package p000X;

/* loaded from: classes11.dex */
public final class TN4 {
    public static final TN4 A04 = new TN4(0, 0, 0, 0);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public TN4(int i, int i2, int i3, int i4) {
        this.A01 = i;
        this.A03 = i2;
        this.A02 = i3;
        this.A00 = i4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TN4) {
                TN4 tn4 = (TN4) obj;
                if (this.A01 != tn4.A01 || this.A03 != tn4.A03 || this.A02 != tn4.A02 || this.A00 != tn4.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A01 * 31) + this.A03) * 31) + this.A02) * 31) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0z("IntRect.fromLTRB(", ", ", ", ", ", ", ')', this.A01, this.A03, this.A02, this.A00);
    }
}
