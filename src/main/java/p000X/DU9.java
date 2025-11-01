package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class DU9 implements InterfaceC36353HPe {
    public final /* synthetic */ InterfaceC89104Dm A00;

    public DU9(InterfaceC89104Dm interfaceC89104Dm) {
        this.A00 = interfaceC89104Dm;
    }

    @Override // p000X.InterfaceC36353HPe
    public void CYB(List list) {
        InterfaceC89104Dm interfaceC89104Dm = this.A00;
        if (interfaceC89104Dm.BV1()) {
            interfaceC89104Dm.resumeWith(AbstractC12100Xa.A0V(list));
        }
    }

    @Override // p000X.InterfaceC36353HPe
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        this.A00.resumeWith(AbstractC22352AkD.A0u(th));
    }
}
