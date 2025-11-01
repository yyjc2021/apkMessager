package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TmM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59329TmM implements InterfaceC60129U9t {
    public TmQ A00;
    public final SN7 A01;
    public final U8c A02;

    public C59329TmM(SN7 sn7, Class cls) {
        this.A01 = sn7;
        this.A02 = new C59335TmX(this, cls, 1);
    }

    @Override // p000X.InterfaceC60129U9t
    public void ADs(TEd tEd) {
        TmQ tmQ = this.A00;
        if (tmQ != null) {
            tmQ.ADs(tEd);
            this.A00 = null;
        }
    }

    @Override // p000X.InterfaceC60129U9t
    public void Ct6(U8b u8b, TEd tEd, AbstractC59288Tlc abstractC59288Tlc) {
        U8c u8c = this.A02;
        TmQ tmQ = new TmQ();
        tmQ.A01 = u8c;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tmQ;
        tmQ.Ct6(new TmS(u8b, this), tEd, abstractC59288Tlc);
        new C59331TmP(this.A01).Ct6(new TmR(this), tEd, abstractC59288Tlc);
    }
}
