package p000X;

import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public final class RCN implements InterfaceC55944Rsv {
    public InterfaceC55944Rsv A00;
    public ExecutorService A01;

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void BtM(Object obj) {
        Exception exc = (Exception) obj;
        C24750yX.A0G(exc, 0);
        this.A01.execute(new RS2(this, exc));
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void C4a(Object obj) {
        Exception exc = (Exception) obj;
        C24750yX.A0G(exc, 0);
        this.A01.execute(new RS3(this, exc));
    }

    @Override // p000X.InterfaceC55944Rsv
    public void CMr(float f) {
        this.A01.execute(new RS4(this, f));
    }

    @Override // p000X.InterfaceC55944Rsv
    public void onStart() {
        this.A01.execute(new RON(this));
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        QPc qPc = (QPc) obj;
        C24750yX.A0G(qPc, 0);
        this.A01.execute(new RS5(this, qPc));
    }
}
