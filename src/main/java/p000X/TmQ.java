package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TmQ implements InterfaceC60129U9t {
    public C58379TCf A00;
    public U8c A01;

    public TmQ(Class cls) {
        this.A01 = new C59335TmX(this, cls, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC60129U9t
    public void ADs(TEd tEd) {
        C58379TCf c58379TCf = this.A00;
        if (c58379TCf != null) {
            TKz.A00(tEd.A00.A02.A03).A00.remove(c58379TCf);
            this.A00 = null;
        }
    }

    @Override // p000X.InterfaceC60129U9t
    public void Ct6(U8b u8b, TEd tEd, AbstractC59288Tlc abstractC59288Tlc) {
        if (abstractC59288Tlc != null) {
            throw AnonymousClass001.A0R("getNextEffectId");
        }
        C58379TCf c58379TCf = new C58379TCf(u8b, tEd, this);
        this.A00 = c58379TCf;
        TKz.A00(tEd.A00.A02.A03).A00(c58379TCf);
    }

    public TmQ() {
        this.A01 = new C59334TmW(this, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
