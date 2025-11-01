package p000X;

/* renamed from: X.5dE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116165dE extends C0JW {
    public final double A00;
    public final double A01;
    public final double A02;
    public final boolean A03;

    public C116165dE(boolean z, double d, double d2, double d3) {
        this.A01 = d;
        this.A02 = d2;
        this.A00 = d3;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C116165dE) {
                C116165dE c116165dE = (C116165dE) obj;
                if (Double.compare(this.A01, c116165dE.A01) != 0 || Double.compare(this.A02, c116165dE.A02) != 0 || Double.compare(this.A00, c116165dE.A00) != 0 || this.A03 != c116165dE.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(((((AbstractC123145qx.A00(this.A01) * 31) + AbstractC123145qx.A00(this.A02)) * 31) + AbstractC123145qx.A00(this.A00)) * 31, this.A03);
    }
}
