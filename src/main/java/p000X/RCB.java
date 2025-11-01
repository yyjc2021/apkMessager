package p000X;

import java.io.File;
import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public final class RCB implements InterfaceC55971RtU {
    public InterfaceC55971RtU A00;
    public ExecutorService A01;

    @Override // p000X.InterfaceC55971RtU
    public void BtL(C53926Qj3 c53926Qj3) {
        C24750yX.A0G(c53926Qj3, 0);
        this.A01.execute(new RS6(c53926Qj3, this));
    }

    @Override // p000X.InterfaceC55971RtU
    public void C3n(C52313PkT c52313PkT, C53926Qj3 c53926Qj3) {
        C24750yX.A0I(c52313PkT, c53926Qj3);
        this.A01.execute(new RUA(c52313PkT, c53926Qj3, this));
    }

    @Override // p000X.InterfaceC55971RtU
    public void CSn(PfG pfG, float f) {
        this.A01.execute(new RUB(pfG, this, f));
    }

    @Override // p000X.InterfaceC55971RtU
    public void CSp(PfG pfG, File file, int i, long j) {
        C24750yX.A0G(file, 0);
        this.A01.execute(new RVT(pfG, this, file, i, j));
    }

    @Override // p000X.InterfaceC55971RtU
    public void CSr(C53774Qan c53774Qan, PfG pfG, int i) {
        C24750yX.A0G(c53774Qan, 2);
        this.A01.execute(new RV6(c53774Qan, pfG, this, i));
    }

    @Override // p000X.InterfaceC55971RtU
    public void onStart() {
        this.A01.execute(new ROP(this));
    }

    @Override // p000X.InterfaceC55971RtU
    public void onSuccess() {
        this.A01.execute(new ROQ(this));
    }
}
