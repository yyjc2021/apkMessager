package p000X;

/* renamed from: X.BVg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23967BVg extends C0JW implements InterfaceC30042E6f {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23967BVg) {
                C23967BVg c23967BVg = (C23967BVg) obj;
                if (!C24750yX.areEqual(this.A00, c23967BVg.A00) || !C24750yX.areEqual(this.A01, c23967BVg.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01);
    }
}
