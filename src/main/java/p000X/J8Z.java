package p000X;

/* loaded from: classes8.dex */
public final class J8Z {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J8Z) {
                J8Z j8z = (J8Z) obj;
                if (!C24750yX.areEqual(this.A00, j8z.A00) || !C24750yX.areEqual(this.A01, j8z.A01) || !C24750yX.areEqual(this.A02, j8z.A02) || !C24750yX.areEqual(this.A03, j8z.A03) || !C24750yX.areEqual(this.A04, j8z.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A00, 31) * 31 * 31)) * 31 * 31));
    }
}
