package p000X;

/* loaded from: classes6.dex */
public final class CYM {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CYM) {
                CYM cym = (CYM) obj;
                if (!C24750yX.areEqual(this.A00, cym.A00) || !C24750yX.areEqual(this.A01, cym.A01) || !C24750yX.areEqual(this.A02, cym.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }
}
