package p000X;

/* loaded from: classes6.dex */
public final class CY7 {
    public int A00;
    public CharSequence A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CY7) {
                CY7 cy7 = (CY7) obj;
                if (!C24750yX.areEqual(this.A01, cy7.A01) || this.A00 != cy7.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A03(this.A01) * 31) + this.A00;
    }
}
