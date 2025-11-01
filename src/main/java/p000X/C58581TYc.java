package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TYc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58581TYc implements InterfaceC60159UBo {
    public long A00;
    public boolean A01;

    @Override // p000X.InterfaceC60159UBo
    public U6A AIp(InterfaceC60051U5l interfaceC60051U5l) {
        C24750yX.A0G(interfaceC60051U5l, 0);
        C58652TaP c58652TaP = new C58652TaP(this);
        boolean z = this.A01;
        S74 s74 = new S74();
        s74.A01 = interfaceC60051U5l;
        s74.A04 = z;
        s74.A00 = Float.NaN;
        s74.A02 = c58652TaP;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s74;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C58581TYc)) {
                return false;
            }
            C58581TYc c58581TYc = (C58581TYc) obj;
            if (this.A01 != c58581TYc.A01 || !C59565TsU.A01(Float.NaN, Float.NaN)) {
                return false;
            }
            long j = this.A00;
            long j2 = c58581TYc.A00;
            long j3 = TVs.A01;
            if (j != j2) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC60159UBo
    public int hashCode() {
        int iA01 = C18N.A01(AbstractC56782gY.A02(this.A01) * 31, Float.NaN) * 31;
        long j = this.A00;
        long j2 = TVs.A01;
        return iA01 + C18O.A00(j);
    }
}
