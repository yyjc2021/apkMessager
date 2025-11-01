package p000X;

/* renamed from: X.Otz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51478Otz extends AbstractC51147Okx {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C51478Otz c51478Otz = (C51478Otz) obj;
                if (!super.A00.equals(((AbstractC51147Okx) c51478Otz).A00) || !AbstractC57752iI.A00(this.A00, c51478Otz.A00) || !AbstractC57752iI.A00(this.A01, c51478Otz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(super.A00, 527) + C18P.A06(this.A00)) * 31) + AbstractC50863Ofy.A0E(this.A01);
    }

    @Override // p000X.AbstractC51147Okx
    public String toString() {
        return AbstractC10760Rg.A0k(super.A00, ": url=", this.A01);
    }
}
