package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tmc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59340Tmc implements InterfaceC60130U9u {
    public final C30471Nz A00;
    public final C48066Mt0 A01;
    public final TM3 A02;

    public C59340Tmc(C30471Nz c30471Nz, C48066Mt0 c48066Mt0, TM3 tm3) {
        this.A01 = c48066Mt0;
        this.A00 = c30471Nz;
        this.A02 = tm3;
    }

    @Override // p000X.InterfaceC60130U9u
    public C30441Nv Atv() {
        C30441Nv c30441Nv = new C30441Nv();
        C48066Mt0 c48066Mt0 = this.A01;
        O1G o1g = new O1G();
        o1g.A00 = c48066Mt0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(o1g);
        C30471Nz c30471Nz = this.A00;
        C59321TmE c59321TmE = new C59321TmE();
        c59321TmE.A00 = c30471Nz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(c59321TmE);
        return c30441Nv;
    }

    @Override // p000X.InterfaceC60130U9u
    public C30441Nv BBX() {
        C30441Nv c30441Nv = new C30441Nv();
        c30441Nv.A00(new SOZ());
        c30441Nv.A00(new SOY());
        return c30441Nv;
    }
}
