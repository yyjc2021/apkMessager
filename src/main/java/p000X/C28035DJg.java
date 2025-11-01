package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DJg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28035DJg implements InterfaceC164447mC {
    public final D53 A00;

    @NeverInline
    public C28035DJg(D53 d53) {
        C24750yX.A0G(d53, 1);
        this.A00 = d53;
    }

    @Override // p000X.InterfaceC164447mC
    public void CuC() {
        int iA0J;
        D53 d53 = this.A00;
        C37521HsG c37521HsG = d53.A04;
        if (c37521HsG == null || (iA0J = c37521HsG.A0J("comment")) < 0) {
            return;
        }
        d53.A01(iA0J, 0);
    }

    @Override // p000X.InterfaceC164447mC
    public void CuD(int i, int i2) {
        this.A00.A01(i, i2);
    }

    @Override // p000X.InterfaceC164447mC
    public void DBA(Integer num, Object obj) {
        int iA0J;
        C24750yX.A0G(num, 2);
        D53 d53 = this.A00;
        C37521HsG c37521HsG = d53.A04;
        if (c37521HsG == null || (iA0J = c37521HsG.A0J(obj)) < 0) {
            return;
        }
        d53.A02(num, iA0J, 0);
    }

    @Override // p000X.InterfaceC164447mC
    public void DBB(Integer num, int i, int i2) {
        C24750yX.A0G(num, 2);
        this.A00.A02(num, i, i2);
    }
}
