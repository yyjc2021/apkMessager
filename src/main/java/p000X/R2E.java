package p000X;

/* loaded from: classes10.dex */
public final class R2E implements InterfaceC22086AfT {
    public final /* synthetic */ C8D2 A00;
    public final /* synthetic */ C53455QIb A01;
    public final /* synthetic */ C53876Qhn A02;
    public final /* synthetic */ C52636Pqi A03;
    public final /* synthetic */ InterfaceC56119RwK A04;

    public R2E(C8D2 c8d2, C53455QIb c53455QIb, C53876Qhn c53876Qhn, C52636Pqi c52636Pqi, InterfaceC56119RwK interfaceC56119RwK) {
        this.A03 = c52636Pqi;
        this.A00 = c8d2;
        this.A04 = interfaceC56119RwK;
        this.A02 = c53876Qhn;
        this.A01 = c53455QIb;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onError(Throwable th) {
        QNZ qnz = this.A01.A01;
        if (qnz != null) {
            qnz.A00();
        }
        this.A03.A03 = null;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onSuccess() {
        C8D2 c8d2 = this.A00;
        InterfaceC56119RwK interfaceC56119RwK = this.A04;
        c8d2.A0I = C0RG.A0N;
        c8d2.A0L(null, interfaceC56119RwK);
        C53876Qhn c53876Qhn = this.A02;
        C53455QIb c53455QIb = this.A01;
        QNZ qnz = c53455QIb.A01;
        C53876Qhn.A02(c53876Qhn, new RT7(new R2C(qnz, interfaceC56119RwK, 0), c53876Qhn, c53455QIb.A02));
    }
}
