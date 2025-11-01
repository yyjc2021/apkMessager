package p000X;

/* renamed from: X.Gtv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35532Gtv implements HO0 {
    public final InterfaceC163557ke A00;
    public final FND A01;

    public C35532Gtv(InterfaceC163557ke interfaceC163557ke, FND fnd) {
        C2N6.A07(interfaceC163557ke, "listItem");
        this.A00 = interfaceC163557ke;
        this.A01 = fnd;
    }

    @Override // p000X.HO0
    public FND BO3() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C35532Gtv) {
                C35532Gtv c35532Gtv = (C35532Gtv) obj;
                if (!C24750yX.areEqual(this.A00, c35532Gtv.A00) || this.A01 != c35532Gtv.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = C2N6.A03(this.A00);
        return (iA03 * 31) + AbstractC165647oU.A08(this.A01);
    }
}
