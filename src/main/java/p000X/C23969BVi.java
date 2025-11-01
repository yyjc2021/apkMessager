package p000X;

/* renamed from: X.BVi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23969BVi extends C0JW implements InterfaceC30043E6g {
    public final String A00;
    public final String A01;

    public C23969BVi(String str, String str2) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23969BVi) {
                C23969BVi c23969BVi = (C23969BVi) obj;
                if (!C24750yX.areEqual(this.A01, c23969BVi.A01) || !C24750yX.areEqual(this.A00, c23969BVi.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + C18P.A05(this.A00);
    }
}
