package p000X;

/* renamed from: X.TmL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59328TmL implements InterfaceC60129U9t {
    public final U8X A00;

    public C59328TmL(U8X u8x) {
        this.A00 = u8x;
    }

    @Override // p000X.InterfaceC60129U9t
    public void ADs(TEd tEd) {
    }

    @Override // p000X.InterfaceC60129U9t
    public void Ct6(U8b u8b, TEd tEd, AbstractC59288Tlc abstractC59288Tlc) {
        if (abstractC59288Tlc != null) {
            throw AnonymousClass001.A0R("getNextEffectId");
        }
        u8b.C2c(this.A00.get(tEd.A00.A02.A00.getState()));
    }
}
