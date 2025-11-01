package p000X;

import java.io.File;
import java.util.List;

/* renamed from: X.RAx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54562RAx implements InterfaceC55970RtT {

    /* renamed from: $t */
    public final int f3180$t;
    public final Object A00;

    public C54562RAx(Object obj, int i) {
        this.f3180$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55970RtT
    public void BtL(C53926Qj3 c53926Qj3) {
        if (this.f3180$t == 0) {
            C24750yX.A0G(c53926Qj3, 0);
            C3p(c53926Qj3, new C52313PkT("cancelled"));
            return;
        }
        C24750yX.A0G(c53926Qj3, 0);
        InterfaceC55970RtT interfaceC55970RtT = ((C52477Po1) this.A00).A00;
        if (interfaceC55970RtT != null) {
            interfaceC55970RtT.BtL(c53926Qj3);
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public void Bwa(List list) {
        switch (this.f3180$t) {
            case 0:
                break;
            case 1:
                ((C52477Po1) this.A00).A01 = true;
                break;
            default:
                C24750yX.A0G(list, 0);
                InterfaceC55970RtT interfaceC55970RtT = ((C52477Po1) this.A00).A00;
                if (interfaceC55970RtT != null) {
                    interfaceC55970RtT.Bwa(list);
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public void C3p(C53926Qj3 c53926Qj3, Throwable th) {
        InterfaceC55970RtT interfaceC55970RtT;
        int i = this.f3180$t;
        C24750yX.A0I(th, c53926Qj3);
        if (i != 0) {
            interfaceC55970RtT = ((C52477Po1) this.A00).A00;
        } else {
            C53913QiV c53913QiV = (C53913QiV) this.A00;
            c53913QiV.A03();
            interfaceC55970RtT = c53913QiV.A0A.A0B;
        }
        if (interfaceC55970RtT != null) {
            interfaceC55970RtT.C3p(c53926Qj3, th);
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public void CMv(double d) {
        double dA00;
        InterfaceC55970RtT interfaceC55970RtT;
        switch (this.f3180$t) {
            case 0:
                return;
            case 1:
                dA00 = AbstractC066207a.A00(d, 0.0d, 1.0d) * 0.5d;
                interfaceC55970RtT = ((C52477Po1) this.A00).A00;
                break;
            default:
                double dA002 = AbstractC066207a.A00(d, 0.0d, 1.0d);
                C52477Po1 c52477Po1 = (C52477Po1) this.A00;
                if (!c52477Po1.A01) {
                    InterfaceC55970RtT interfaceC55970RtT2 = c52477Po1.A00;
                    if (interfaceC55970RtT2 != null) {
                        interfaceC55970RtT2.CMv(dA002);
                        return;
                    }
                    return;
                }
                dA00 = 0.5d + (dA002 * 0.5d);
                interfaceC55970RtT = c52477Po1.A00;
                break;
        }
        if (interfaceC55970RtT != null) {
            interfaceC55970RtT.CMv(dA00);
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
        InterfaceC55970RtT interfaceC55970RtT;
        if (1 - this.f3180$t != 0 || (interfaceC55970RtT = ((C52477Po1) this.A00).A00) == null) {
            return;
        }
        interfaceC55970RtT.onStart();
    }
}
