package p000X;

import java.io.File;
import java.util.List;

/* loaded from: classes10.dex */
public final class P6C extends AbstractC54560RAv {
    public final InterfaceC55970RtT A00;
    public final boolean A01;
    public final C53778Qax A02;
    public final /* synthetic */ C53913QiV A03;

    public P6C(InterfaceC55970RtT interfaceC55970RtT, C53778Qax c53778Qax, C53913QiV c53913QiV, boolean z) {
        this.A03 = c53913QiV;
        this.A02 = c53778Qax;
        this.A00 = interfaceC55970RtT;
        this.A01 = z;
    }

    @Override // p000X.InterfaceC55970RtT
    public void Bwa(List list) {
        InterfaceC55970RtT interfaceC55970RtT;
        C24750yX.A0G(list, 0);
        File file = ((C53774Qan) list.get(0)).A0M;
        C53913QiV c53913QiV = this.A03;
        c53913QiV.A0D.put(this.A02, file);
        if (this.A01 || (interfaceC55970RtT = c53913QiV.A00) == null) {
            return;
        }
        interfaceC55970RtT.Bwa(list);
    }

    @Override // p000X.InterfaceC55970RtT
    public /* bridge */ /* synthetic */ void C3p(C53926Qj3 c53926Qj3, Throwable th) {
        C24750yX.A0I(th, c53926Qj3);
        InterfaceC55970RtT interfaceC55970RtT = this.A00;
        if (interfaceC55970RtT != null) {
            interfaceC55970RtT.C3p(c53926Qj3, th);
        }
    }
}
