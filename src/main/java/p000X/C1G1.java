package p000X;

/* renamed from: X.1G1 */
/* loaded from: classes2.dex */
public final class C1G1 implements C4DJ {
    public static final int[] A04 = new int[0];
    public final C28521Fb A00;
    public final C1D3 A01;
    public final C1FG A02;
    public final InterfaceC12750aj A03;

    public C1G1(C28521Fb c28521Fb, C1D3 c1d3, C1FG c1fg, InterfaceC12750aj interfaceC12750aj) {
        C24750yX.A0G(interfaceC12750aj, 1);
        C24750yX.A0G(c1d3, 2);
        C24750yX.A0G(c1fg, 3);
        C24750yX.A0G(c28521Fb, 4);
        this.A03 = interfaceC12750aj;
        this.A01 = c1d3;
        this.A02 = c1fg;
        this.A00 = c28521Fb;
    }

    @Override // p000X.C4DJ
    public void Bf8(int i, int i2, int i3, String str) {
        C24750yX.A0G(str, 3);
        this.A00.A00("logStringImpression", new RunnableC32831aq(this, String.valueOf(i), str, new int[]{1, i3}, i2));
    }

    @Override // p000X.C4DJ
    public void Bf9(int i, int i2, String str) {
        C24750yX.A0G(str, 2);
        this.A00.A00("logStringImpression", new RunnableC32831aq(this, String.valueOf(i), str, A04, i2));
    }

    @Override // p000X.C4DJ
    public void BfA(int i, int i2, String str) {
        C24750yX.A0G(str, 2);
        this.A00.A00("logStringImpression", new RunnableC32831aq(this, String.valueOf(i), str, A04, i2));
    }
}
