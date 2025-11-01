package p000X;

/* loaded from: classes10.dex */
public final class PcJ extends AbstractC54207QyL {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PcJ pcJ = (PcJ) obj;
                if (!AbstractC57752iI.A00(this.A00, pcJ.A00) || !AbstractC57752iI.A00(this.A01, pcJ.A01) || !AbstractC57752iI.A00(this.A02, pcJ.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + C18P.A06(this.A01)) * 31) + C18P.A06(this.A00)) * 31) + AbstractC50863Ofy.A0E(this.A02);
    }

    @Override // p000X.AbstractC54207QyL
    public String toString() {
        return AbstractC10760Rg.A12(super.A00, ": domain=", this.A01, ", description=", this.A00);
    }
}
