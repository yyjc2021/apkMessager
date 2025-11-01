package p000X;

/* renamed from: X.JYd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40924JYd {
    public final int A00;
    public final int A01;

    public C40924JYd(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C40924JYd c40924JYd = (C40924JYd) obj;
                if (this.A00 != c40924JYd.A00 || this.A01 != c40924JYd.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0g("UTF16Range(", ", ", ')', this.A01, this.A00);
    }
}
