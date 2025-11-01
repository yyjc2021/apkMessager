package p000X;

import java.io.File;

/* renamed from: X.RAv */
/* loaded from: classes10.dex */
public abstract class AbstractC54560RAv implements InterfaceC55970RtT {
    @Override // p000X.InterfaceC55970RtT
    public void BtL(C53926Qj3 c53926Qj3) {
        if (this instanceof P6C) {
            C24750yX.A0G(c53926Qj3, 0);
            InterfaceC55970RtT interfaceC55970RtT = ((P6C) this).A00;
            if (interfaceC55970RtT != null) {
                interfaceC55970RtT.BtL(c53926Qj3);
            }
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public void CMv(double d) {
        InterfaceC55970RtT interfaceC55970RtT;
        if (this instanceof P6C) {
            P6C p6c = (P6C) this;
            if (p6c.A01 || (interfaceC55970RtT = p6c.A03.A00) == null) {
                return;
            }
            interfaceC55970RtT.CMv(d);
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public void CSo(File file, long j) {
    }

    @Override // p000X.InterfaceC55970RtT
    public void CSq(C53774Qan c53774Qan) {
    }

    @Override // p000X.InterfaceC55970RtT
    public void onStart() {
    }
}
