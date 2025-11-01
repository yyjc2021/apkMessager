package p000X;

/* loaded from: classes6.dex */
public final class BVY extends C0JW implements InterfaceC30037E6a {
    public final String A00;
    public final String A01;

    public BVY(String str, String str2) {
        this.A01 = str;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVY) {
                BVY bvy = (BVY) obj;
                if (!C24750yX.areEqual(this.A01, bvy.A01) || !C24750yX.areEqual(this.A00, bvy.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A05(this.A01) * 31) + AbstractC93734aB.A04(this.A00);
    }
}
