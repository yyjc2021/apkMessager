package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tmd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59341Tmd implements InterfaceC60130U9u {
    public TCC A00;
    public final C30471Nz A01;
    public final TM3 A02;
    public final TCB A03;
    public final TLI A04;
    public final C47859MpU A05;
    public final FYO A06;

    public C59341Tmd(C30471Nz c30471Nz, TM3 tm3, TCB tcb, TLI tli, C47859MpU c47859MpU, FYO fyo) {
        this.A03 = tcb;
        this.A04 = tli;
        this.A01 = c30471Nz;
        this.A05 = c47859MpU;
        this.A06 = fyo;
        this.A02 = tm3;
    }

    @Override // p000X.InterfaceC60130U9u
    public C30441Nv Atv() {
        TCB tcb = this.A03;
        C59318TmA c59318TmA = new C59318TmA();
        c59318TmA.A00 = tcb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TLI tli = this.A04;
        TmC tmC = new TmC();
        tmC.A00 = tli;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C30471Nz c30471Nz = this.A01;
        C59320TmD c59320TmD = new C59320TmD();
        c59320TmD.A00 = c30471Nz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C47859MpU c47859MpU = this.A05;
        O1F o1f = new O1F();
        o1f.A00 = c47859MpU;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FYO fyo = this.A06;
        H70 h70 = new H70();
        h70.A00 = fyo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C30441Nv c30441Nv = new C30441Nv(c59318TmA, tmC, c59320TmD, o1f, h70);
        TCC tcc = this.A00;
        if (tcc != null) {
            C59319TmB c59319TmB = new C59319TmB();
            c59319TmB.A00 = tcc;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c30441Nv.A00(c59319TmB);
        }
        return c30441Nv;
    }

    @Override // p000X.InterfaceC60130U9u
    public C30441Nv BBX() {
        return new C30441Nv(new SOF(), new SO6(), new SO9());
    }
}
