package p000X;

/* loaded from: classes6.dex */
public final class CYT {
    public CharSequence A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CYT) {
                CYT cyt = (CYT) obj;
                if (!C24750yX.areEqual(this.A01, cyt.A01) || !C24750yX.areEqual(this.A00, cyt.A00) || !C24750yX.areEqual(this.A02, cyt.A02) || !C24750yX.areEqual(this.A03, cyt.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01))));
    }
}
