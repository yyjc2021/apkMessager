package p000X;

/* loaded from: classes6.dex */
public final class CYB {
    public CharSequence A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CYB) {
                CYB cyb = (CYB) obj;
                if (!C24750yX.areEqual(this.A00, cyb.A00) || !C24750yX.areEqual(this.A01, cyb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }
}
