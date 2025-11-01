package p000X;

/* renamed from: X.A9m, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21130A9m implements InterfaceC22160Ago {
    public final /* synthetic */ C190688yP A00;

    public C21130A9m(C190688yP c190688yP) {
        this.A00 = c190688yP;
    }

    @Override // p000X.InterfaceC22160Ago
    public int Ah1() {
        C190688yP c190688yP = this.A00;
        C174378Ce c174378CeA04 = c190688yP.A0G.A04(c190688yP.A08.BAg(), c190688yP.A08.AtR(), c190688yP.A08.AtG());
        int i = c174378CeA04.A01;
        int i2 = c174378CeA04.A00;
        float fHeight = c190688yP.A04.height();
        int i3 = c190688yP.A01;
        if (i3 != 1 && i3 != 3) {
            i = i2;
        }
        return (int) (i * fHeight);
    }

    @Override // p000X.InterfaceC22160Ago
    public int Ah3() {
        C190688yP c190688yP = this.A00;
        C174378Ce c174378CeA04 = c190688yP.A0G.A04(c190688yP.A08.BAg(), c190688yP.A08.AtR(), c190688yP.A08.AtG());
        int i = c174378CeA04.A01;
        int i2 = c174378CeA04.A00;
        float fWidth = c190688yP.A04.width();
        int i3 = c190688yP.A01;
        if (i3 == 1 || i3 == 3) {
            i = i2;
        }
        return (int) (i * fWidth);
    }

    @Override // p000X.InterfaceC22160Ago
    public EnumC52169Pdz AjI() {
        return this.A00.A08.BAg();
    }
}
