package p000X;

/* loaded from: classes6.dex */
public final class BVZ extends C0JW implements InterfaceC30038E6b {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVZ) {
                BVZ bvz = (BVZ) obj;
                if (!C24750yX.areEqual(this.A01, bvz.A01) || !C24750yX.areEqual(this.A00, bvz.A00)) {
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
