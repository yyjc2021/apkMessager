package p000X;

/* loaded from: classes10.dex */
public final class R4V implements InterfaceC55930Rsg {
    public final /* synthetic */ P12 A00;
    public final /* synthetic */ QRb A01;
    public final /* synthetic */ QXM A02;
    public final /* synthetic */ String A03;

    public R4V(P12 p12, QRb qRb, QXM qxm, String str) {
        this.A01 = qRb;
        this.A00 = p12;
        this.A02 = qxm;
        this.A03 = str;
    }

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
        QRb qRb = this.A01;
        P12 p12 = this.A00;
        qRb.A03(p12.A03);
        QXM.A01(p12, this.A02, C0RG.A1O, this.A03);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) {
        QRb qRb = this.A01;
        P12 p12 = this.A00;
        qRb.A03(p12.A03);
        QXM.A01(p12, this.A02, C0RG.A15, this.A03);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        C24750yX.A0G(c52312PkR, 0);
        QRb qRb = this.A01;
        P12 p12 = this.A00;
        qRb.A03(p12.A03);
        QXM qxm = this.A02;
        qxm.A02.A00(p12, C0RG.A1G, this.A03, "Upload failure", c52312PkR, qxm.A09);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void CMr(float f) {
    }

    @Override // p000X.InterfaceC55930Rsg
    public void onStart() {
    }
}
