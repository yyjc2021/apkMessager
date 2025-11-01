package p000X;

/* loaded from: classes10.dex */
public final class PcI extends AbstractC54207QyL {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PcI pcI = (PcI) obj;
                if (!super.A00.equals(((AbstractC54207QyL) pcI).A00) || !AbstractC57752iI.A00(this.A00, pcI.A00) || !AbstractC57752iI.A00(this.A01, pcI.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(super.A00, 527) + C18P.A06(this.A00)) * 31) + AbstractC50863Ofy.A0E(this.A01);
    }

    @Override // p000X.AbstractC54207QyL
    public String toString() {
        return AbstractC10760Rg.A0k(super.A00, ": url=", this.A01);
    }
}
