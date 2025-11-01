package p000X;

/* renamed from: X.Pu0 */
/* loaded from: classes10.dex */
public final class C52821Pu0 {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C52821Pu0 c52821Pu0 = (C52821Pu0) obj;
                if (!AbstractC57752iI.A00(this.A01, c52821Pu0.A01) || !AbstractC57752iI.A00(this.A02, c52821Pu0.A02) || !AbstractC57752iI.A00(this.A00, c52821Pu0.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A03(this.A01) + C18P.A06(this.A02)) * 31) + AbstractC50863Ofy.A0E(this.A00);
    }
}
