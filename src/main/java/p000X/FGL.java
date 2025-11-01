package p000X;

/* loaded from: classes7.dex */
public final class FGL extends AbstractC32583FQh {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FGL) {
                FGL fgl = (FGL) obj;
                if (!C24750yX.areEqual(this.A00, fgl.A00) || !C24750yX.areEqual(this.A01, fgl.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A05(this.A00) * 31) + AbstractC93734aB.A04(this.A01);
    }
}
