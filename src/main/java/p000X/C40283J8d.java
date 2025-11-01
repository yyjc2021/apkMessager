package p000X;

/* renamed from: X.J8d, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40283J8d {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40283J8d) {
                C40283J8d c40283J8d = (C40283J8d) obj;
                if (this.A00 != c40283J8d.A00 || this.A01 != c40283J8d.A01 || this.A02 != c40283J8d.A02 || this.A03 != c40283J8d.A03 || this.A04 != c40283J8d.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((this.A00 + 31) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03) * 31) + this.A04;
    }
}
