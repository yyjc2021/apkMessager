package p000X;

/* renamed from: X.R2r, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54367R2r implements InterfaceC55858RrB {
    public final /* synthetic */ C53912QiU A00;
    public final /* synthetic */ InterfaceC55993Rtu A01;

    public C54367R2r(C53912QiU c53912QiU, InterfaceC55993Rtu interfaceC55993Rtu) {
        this.A00 = c53912QiU;
        this.A01 = interfaceC55993Rtu;
    }

    @Override // p000X.InterfaceC55858RrB
    public QPw BIh(Long l, String str) {
        C24750yX.A0G(str, 0);
        C54448R6h c54448R6h = (C54448R6h) this.A01;
        if (c54448R6h.A06.A00.get(str) != null) {
            return c54448R6h.A06.A00(str).A00(null).getTexture();
        }
        throw AbstractC10760Rg.A04("Missing input texture: ", str);
    }

    @Override // p000X.InterfaceC55858RrB
    public QPw BIi(Long l, Long l2, String str) {
        C24750yX.A0G(str, 0);
        C54448R6h c54448R6h = (C54448R6h) this.A01;
        if (c54448R6h.A06.A00.get(str) != null) {
            return c54448R6h.A06.A00(str).A00(l2).getTexture();
        }
        throw AbstractC10760Rg.A04("Missing input texture: ", str);
    }

    @Override // p000X.InterfaceC55858RrB
    public void CqF(String str) {
        C24750yX.A0G(str, 0);
        ((C54448R6h) this.A01).A06.A00(str);
    }
}
