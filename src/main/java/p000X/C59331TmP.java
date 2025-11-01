package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TmP */
/* loaded from: classes11.dex */
public final class C59331TmP implements InterfaceC60129U9t {
    public final Object A00;

    public C59331TmP(Object obj) {
        this.A00 = obj;
    }

    public static C59331TmP A00(Object obj) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C59331TmP(obj);
    }

    @Override // p000X.InterfaceC60129U9t
    public void ADs(TEd tEd) {
    }

    @Override // p000X.InterfaceC60129U9t
    public void Ct6(U8b u8b, TEd tEd, AbstractC59288Tlc abstractC59288Tlc) {
        if (abstractC59288Tlc != null) {
            throw AnonymousClass001.A0R("getNextEffectId");
        }
        Tw4 tw4 = new Tw4(u8b, tEd, this);
        TCD tcd = tEd.A00.A02.A05;
        C58383TCj c58383TCj = new C58383TCj(tcd, tw4);
        C58383TCj c58383TCj2 = tcd.A01;
        if (c58383TCj2 == null) {
            tcd.A01 = c58383TCj;
            tcd.A00 = c58383TCj;
        } else {
            c58383TCj2.A00 = c58383TCj;
            tcd.A01 = c58383TCj;
        }
    }
}
