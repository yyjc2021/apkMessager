package p000X;

/* loaded from: classes8.dex */
public final class J8V {
    public EnumC39775Iui A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J8V) {
                J8V j8v = (J8V) obj;
                if (this.A00 != j8v.A00 || !C24750yX.areEqual(this.A02, j8v.A02) || !C24750yX.areEqual(this.A01, j8v.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A00, this.A02, this.A01);
    }
}
