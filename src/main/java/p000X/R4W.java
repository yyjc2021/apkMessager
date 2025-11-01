package p000X;

import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public final class R4W implements InterfaceC56120RwL {
    public InterfaceC56120RwL A00;
    public ExecutorService A01;

    @Override // p000X.InterfaceC56120RwL
    public void BsM(long j) {
        this.A01.execute(new RS7(this, j));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
        this.A01.execute(new ROR(this));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) {
        C24750yX.A0G(c53928Qj7, 0);
        this.A01.execute(new RS8(c53928Qj7, this));
    }

    @Override // p000X.InterfaceC56120RwL
    public void C4J(Exception exc, String str, String str2, Map map, int i, long j, boolean z) {
        AbstractC22360AkL.A1N(str, str2);
        this.A01.execute(new RW7(this, exc, str, str2, map, i, j, z));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        C24750yX.A0G(c52312PkR, 0);
        this.A01.execute(new RS9(c52312PkR, this));
    }

    @Override // p000X.InterfaceC56120RwL
    public void C5t(String str, Map map) {
        this.A01.execute(new RUC(this, str, map));
    }

    @Override // p000X.InterfaceC56120RwL
    public void C5u(String str, Map map, boolean z) {
        this.A01.execute(new RV7(this, str, map, z));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void CMr(float f) {
        this.A01.execute(new RSA(this, f));
    }

    @Override // p000X.InterfaceC56120RwL
    public void CTI(long j, boolean z) {
        this.A01.execute(new RUD(this, j, z));
    }

    @Override // p000X.InterfaceC56120RwL
    public void CTN(String str, Map map) {
        this.A01.execute(new RUE(this, str, map));
    }

    @Override // p000X.InterfaceC56120RwL
    public void CbM(QPH qph) {
        this.A01.execute(new RSB(qph, this));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void onStart() {
        this.A01.execute(new ROS(this));
    }
}
