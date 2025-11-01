package p000X;

/* loaded from: classes6.dex */
public final class CY9 {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CY9) {
                CY9 cy9 = (CY9) obj;
                if (this.A00 != cy9.A00 || this.A01 != cy9.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.A00 + 31) * 31) + this.A01;
    }
}
