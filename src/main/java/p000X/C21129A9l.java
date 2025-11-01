package p000X;

/* renamed from: X.A9l, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21129A9l implements InterfaceC22160Ago {
    public final /* synthetic */ C190688yP A00;

    public C21129A9l(C190688yP c190688yP) {
        this.A00 = c190688yP;
    }

    @Override // p000X.InterfaceC22160Ago
    public int Ah1() {
        C190688yP c190688yP = this.A00;
        int iAtR = c190688yP.A08.AtR();
        int iAtG = c190688yP.A08.AtG();
        float fHeight = c190688yP.A04.height();
        int i = c190688yP.A01;
        if (i != 1 && i != 3) {
            iAtR = iAtG;
        }
        return (int) (iAtR * fHeight);
    }

    @Override // p000X.InterfaceC22160Ago
    public int Ah3() {
        C190688yP c190688yP = this.A00;
        int iAtR = c190688yP.A08.AtR();
        int iAtG = c190688yP.A08.AtG();
        float fWidth = c190688yP.A04.width();
        int i = c190688yP.A01;
        if (i == 1 || i == 3) {
            iAtR = iAtG;
        }
        return (int) (iAtR * fWidth);
    }

    @Override // p000X.InterfaceC22160Ago
    public EnumC52169Pdz AjI() {
        return this.A00.A08.BAg();
    }
}
