package p000X;

/* loaded from: classes8.dex */
public final class JA1 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JA1) {
                JA1 ja1 = (JA1) obj;
                if (this.A01 != ja1.A01 || this.A03 != ja1.A03 || this.A02 != ja1.A02 || this.A00 != ja1.A00) {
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
        return AbstractC10760Rg.A0z("InsetsValues(left=", ", top=", ", right=", ", bottom=", ')', this.A01, this.A03, this.A02, this.A00);
    }
}
