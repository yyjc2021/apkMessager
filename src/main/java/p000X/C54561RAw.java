package p000X;

import java.io.File;
import java.io.IOException;
import java.util.List;

/* renamed from: X.RAw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54561RAw implements InterfaceC55970RtT {
    public C53606QRl A00;
    public InterfaceC56077RvR A01;
    public InterfaceC55970RtT A02;
    public QZ6 A03;

    @Override // p000X.InterfaceC55970RtT
    public void BtL(C53926Qj3 c53926Qj3) {
        InterfaceC55970RtT interfaceC55970RtT = this.A02;
        if (interfaceC55970RtT != null) {
            interfaceC55970RtT.BtL(c53926Qj3);
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public void Bwa(List list) {
        C53606QRl c53606QRl = this.A00;
        if (c53606QRl != null) {
            c53606QRl.A01();
        }
        InterfaceC55970RtT interfaceC55970RtT = this.A02;
        if (interfaceC55970RtT != null) {
            interfaceC55970RtT.Bwa(list);
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public /* bridge */ /* synthetic */ void C3p(C53926Qj3 c53926Qj3, Throwable th) {
        Exception exc = (Exception) th;
        C53606QRl c53606QRl = this.A00;
        if (c53606QRl != null) {
            Exception c52313PkT = exc instanceof C52313PkT ? exc : new C52313PkT(AbstractC10760Rg.A0k("Failed to resize video (", exc.getMessage(), ")"), exc);
            QZ6 qz6 = this.A03;
            C54044Qmv c54044Qmv = qz6.A0C;
            if (c54044Qmv != null) {
                try {
                    C53733QZw c53733QZwA00 = AbstractC53803QbZ.A00(new C54549RAk(), this.A01, c54044Qmv, false, true, false, true, qz6.A0E.A1t());
                    AnonymousClass066.A00(c53733QZwA00);
                    c53606QRl.A04("media_metadata", c53733QZwA00.toString());
                } catch (Exception unused) {
                }
                c53606QRl.A04("media_composition", c54044Qmv.toString());
            }
            c53606QRl.A04("resize_status", c53926Qj3.toString());
            c53606QRl.A03(c52313PkT);
        }
        InterfaceC55970RtT interfaceC55970RtT = this.A02;
        if (interfaceC55970RtT != null) {
            interfaceC55970RtT.C3p(c53926Qj3, exc);
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public void CMv(double d) {
        InterfaceC55970RtT interfaceC55970RtT = this.A02;
        if (interfaceC55970RtT != null) {
            interfaceC55970RtT.CMv(d);
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public void CSo(File file, long j) {
        InterfaceC55970RtT interfaceC55970RtT = this.A02;
        if (interfaceC55970RtT != null) {
            interfaceC55970RtT.CSo(file, j);
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public void CSq(C53774Qan c53774Qan) {
        C53606QRl c53606QRl = this.A00;
        if (c53606QRl != null) {
            c53606QRl.A04("creation_feature_params", c53774Qan.A0K.A0S.toString());
        }
        InterfaceC55970RtT interfaceC55970RtT = this.A02;
        if (interfaceC55970RtT != null) {
            interfaceC55970RtT.CSq(c53774Qan);
        }
    }

    @Override // p000X.InterfaceC55970RtT
    public void onStart() {
        C53606QRl c53606QRl = this.A00;
        if (c53606QRl != null) {
            QZ6 qz6 = this.A03;
            C54044Qmv c54044Qmv = qz6.A0C;
            if (c54044Qmv != null) {
                try {
                    c53606QRl.A04("media_metadata", AbstractC53803QbZ.A00(new C54549RAk(), this.A01, c54044Qmv, false, true, false, true, qz6.A0E.A1t()).toString());
                    c53606QRl.A04("media_composition", c54044Qmv.toString());
                } catch (IOException unused) {
                }
            }
            c53606QRl.A02();
            c53606QRl.A04("media_metadata", "");
            c53606QRl.A04("media_composition", "");
        }
        InterfaceC55970RtT interfaceC55970RtT = this.A02;
        if (interfaceC55970RtT != null) {
            interfaceC55970RtT.onStart();
        }
    }
}
