package p000X;

import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.Bo4 */
/* loaded from: classes6.dex */
public final class C24951Bo4 extends C1H4 {
    public final int A00;
    public final InterfaceC22212Ahp A01;
    public final HeterogeneousMap A02;
    public final C1GB A03;

    public C24951Bo4(C1GB c1gb, InterfaceC22212Ahp interfaceC22212Ahp, HeterogeneousMap heterogeneousMap, int i) {
        C24750yX.A0G(interfaceC22212Ahp, 4);
        this.A03 = c1gb;
        this.A00 = i;
        this.A02 = heterogeneousMap;
        this.A01 = interfaceC22212Ahp;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2GO c2goA00 = C2GL.A00(AbstractC165617oR.A0I(c479229a));
        C29Y c29y = C29X.A02;
        AbstractC22360AkL.A1D(c2goA00, AbstractC22360AkL.A0V(null, C29973E3o.A00(this, 2)), C0RG.A01, C29973E3o.A00(this, 3));
        c2goA00.A2P(this.A03);
        return c2goA00.A2N();
    }
}
