package p000X;

/* loaded from: classes6.dex */
public final class CYG {
    public int A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof CYG)) {
                CYG cyg = (CYG) obj;
                if (!C24750yX.areEqual(this.A01, cyg.A01) || this.A00 != cyg.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A06(this, this.A01, Integer.valueOf(this.A00));
    }
}
