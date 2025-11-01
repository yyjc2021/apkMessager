package p000X;

/* loaded from: classes7.dex */
public final class EHD {
    public final int A00;
    public final int A01;
    public final int A02;

    public EHD(int i, int i2, int i3) {
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EHD) {
                EHD ehd = (EHD) obj;
                if (this.A00 != ehd.A00 || this.A01 != ehd.A01 || this.A02 != ehd.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((this.A00 + 31) * 31) + this.A01) * 31) + this.A02;
    }
}
