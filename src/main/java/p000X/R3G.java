package p000X;

/* loaded from: classes10.dex */
public final class R3G implements InterfaceC55639Rm2 {
    public final /* synthetic */ C8D2 A00;
    public final /* synthetic */ C53455QIb A01;
    public final /* synthetic */ C53876Qhn A02;
    public final /* synthetic */ C52636Pqi A03;

    public R3G(C8D2 c8d2, C53455QIb c53455QIb, C53876Qhn c53876Qhn, C52636Pqi c52636Pqi) {
        this.A03 = c52636Pqi;
        this.A02 = c53876Qhn;
        this.A01 = c53455QIb;
        this.A00 = c8d2;
    }

    @Override // p000X.InterfaceC55639Rm2
    public void BwZ() {
        this.A03.A01.post(new RunnableC54736RLg(this));
    }
}
