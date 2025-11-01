package p000X;

/* renamed from: X.Ou0, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51479Ou0 extends AbstractC51147Okx {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C51479Ou0 c51479Ou0 = (C51479Ou0) obj;
                if (!AbstractC57752iI.A00(this.A00, c51479Ou0.A00) || !AbstractC57752iI.A00(this.A01, c51479Ou0.A01) || !AbstractC57752iI.A00(this.A02, c51479Ou0.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + C18P.A06(this.A01)) * 31) + C18P.A06(this.A00)) * 31) + AbstractC50863Ofy.A0E(this.A02);
    }

    @Override // p000X.AbstractC51147Okx
    public String toString() {
        return AbstractC10760Rg.A12(super.A00, ": domain=", this.A01, ", description=", this.A00);
    }
}
