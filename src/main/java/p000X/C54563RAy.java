package p000X;

import java.io.File;
import java.util.List;

/* renamed from: X.RAy */
/* loaded from: classes10.dex */
public final class C54563RAy implements InterfaceC55970RtT {
    public InterfaceC55971RtU A00;
    public PfG A01;
    public final /* synthetic */ RCI A02;

    public C54563RAy(RCI rci, PfG pfG, InterfaceC55971RtU interfaceC55971RtU) {
        this.A02 = rci;
        this.A01 = pfG;
        this.A00 = interfaceC55971RtU;
    }

    @Override // p000X.InterfaceC55970RtT
    public void BtL(C53926Qj3 c53926Qj3) {
        this.A00.BtL(c53926Qj3);
    }

    @Override // p000X.InterfaceC55970RtT
    public void Bwa(List list) {
        this.A00.onSuccess();
    }

    @Override // p000X.InterfaceC55970RtT
    public /* bridge */ /* synthetic */ void C3p(C53926Qj3 c53926Qj3, Throwable th) {
        this.A00.C3n((C52313PkT) th, c53926Qj3);
    }

    @Override // p000X.InterfaceC55970RtT
    public void CMv(double d) {
        this.A00.CSn(this.A01, (float) d);
    }

    @Override // p000X.InterfaceC55970RtT
    public void CSo(File file, long j) {
        InterfaceC55971RtU interfaceC55971RtU;
        int i;
        PfG pfG = this.A01;
        PfG pfG2 = PfG.A04;
        if (pfG == pfG2) {
            interfaceC55971RtU = this.A00;
            i = this.A02.A02;
        } else {
            pfG2 = PfG.A02;
            if (pfG == pfG2) {
                interfaceC55971RtU = this.A00;
                i = this.A02.A00;
            } else {
                pfG2 = PfG.A03;
                if (pfG != pfG2) {
                    return;
                }
                interfaceC55971RtU = this.A00;
                i = this.A02.A01;
            }
        }
        interfaceC55971RtU.CSp(pfG2, file, i, j);
    }

    @Override // p000X.InterfaceC55970RtT
    public void CSq(C53774Qan c53774Qan) {
        PfG pfG = this.A01;
        if (pfG == PfG.A04) {
            InterfaceC55971RtU interfaceC55971RtU = this.A00;
            RCI rci = this.A02;
            interfaceC55971RtU.CSr(c53774Qan, pfG, rci.A02);
            rci.A02++;
            return;
        }
        if (pfG == PfG.A02) {
            InterfaceC55971RtU interfaceC55971RtU2 = this.A00;
            RCI rci2 = this.A02;
            interfaceC55971RtU2.CSr(c53774Qan, pfG, rci2.A00);
            rci2.A00++;
            return;
        }
        if (pfG == PfG.A03) {
            InterfaceC55971RtU interfaceC55971RtU3 = this.A00;
            RCI rci3 = this.A02;
            interfaceC55971RtU3.CSr(c53774Qan, pfG, rci3.A01);
            rci3.A01++;
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public void onStart() {
        RCI rci = this.A02;
        QSX qsx = rci.A0D;
        if (qsx != null && qsx.A21()) {
            PfG pfG = this.A01;
            if (pfG == PfG.A04) {
                rci.A02 = 0;
            } else if (pfG == PfG.A02) {
                rci.A00 = 0;
            } else if (pfG == PfG.A03) {
                rci.A01 = 0;
            }
        }
        this.A00.onStart();
    }
}
