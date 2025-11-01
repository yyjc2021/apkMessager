package p000X;

/* loaded from: classes5.dex */
public final class AFX implements InterfaceC22013AeB {
    public final /* synthetic */ InterfaceC22013AeB A00;
    public final /* synthetic */ C8E4 A01;
    public final /* synthetic */ Integer A02;

    public AFX(InterfaceC22013AeB interfaceC22013AeB, C8E4 c8e4, Integer num) {
        this.A01 = c8e4;
        this.A02 = num;
        this.A00 = interfaceC22013AeB;
    }

    @Override // p000X.InterfaceC22013AeB
    public void C61() {
        this.A01.A06(new C9TU(20000, AbstractC10760Rg.A0Z("prepare must be called before start. Current state: ", AbstractC52934Pvw.A00(this.A02))));
        this.A00.C61();
    }
}
