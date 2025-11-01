package p000X;

/* renamed from: X.65I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C65I {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C65I) {
                C65I c65i = (C65I) obj;
                if (this.A00 != c65i.A00 || this.A01 != c65i.A01 || this.A04 != c65i.A04 || this.A02 != c65i.A02 || this.A03 != c65i.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C2N6.A02(((this.A00 + 31) * 31) + this.A01, this.A04) * 31) + this.A02) * 31) + this.A03;
    }
}
