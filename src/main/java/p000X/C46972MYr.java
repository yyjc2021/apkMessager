package p000X;

/* renamed from: X.MYr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46972MYr {
    public int A00;
    public int A01;
    public int A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46972MYr) {
                C46972MYr c46972MYr = (C46972MYr) obj;
                if (this.A03 != c46972MYr.A03 || this.A00 != c46972MYr.A00 || this.A01 != c46972MYr.A01 || this.A02 != c46972MYr.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((C2N6.A05(this.A03) * 31) + this.A00) * 31) + 128) * 31) + this.A01) * 31) + this.A02;
    }
}
