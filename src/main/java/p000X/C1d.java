package p000X;

/* loaded from: classes6.dex */
public final class C1d extends CPO {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1d) {
                C1d c1d = (C1d) obj;
                if (this.A01 != c1d.A01 || this.A00 != c1d.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }
}
