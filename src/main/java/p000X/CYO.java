package p000X;

/* loaded from: classes6.dex */
public final class CYO {
    public int A00;
    public int A01;
    public int A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CYO) {
                CYO cyo = (CYO) obj;
                if (this.A00 != cyo.A00 || this.A01 != cyo.A01 || this.A02 != cyo.A02) {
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
