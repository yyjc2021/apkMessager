package p000X;

/* loaded from: classes7.dex */
public final class FgI {
    public int A00;
    public U9Q A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FgI) {
                FgI fgI = (FgI) obj;
                if (!C24750yX.areEqual(this.A01, fgI.A01) || this.A00 != fgI.A00 || !C24750yX.areEqual(this.A02, fgI.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A03(this.A01) * 31) + this.A00);
    }
}
