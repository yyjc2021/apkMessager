package p000X;

/* renamed from: X.MYw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46977MYw {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46977MYw) {
                C46977MYw c46977MYw = (C46977MYw) obj;
                if (!C24750yX.areEqual(this.A01, c46977MYw.A01) || this.A00 != c46977MYw.A00 || !C24750yX.areEqual(this.A02, c46977MYw.A02) || !C24750yX.areEqual(this.A03, c46977MYw.A03) || !C24750yX.areEqual(this.A04, c46977MYw.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, (C2N6.A03(this.A01) * 31) + this.A00)));
    }
}
