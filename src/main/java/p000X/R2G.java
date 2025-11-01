package p000X;

import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class R2G implements InterfaceC55901Rs3 {
    public WeakReference A00;

    @Override // p000X.InterfaceC55901Rs3
    public void Bsl(Exception exc) {
        C24750yX.A0G(exc, 0);
        R4H r4h = (R4H) this.A00.get();
        if (r4h != null) {
            C18960nH.A0H("LiteCameraViewCoordinator", "onCameraError", exc);
            r4h.A04.BtU();
        }
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsp() {
        R4H r4h = (R4H) this.A00.get();
        if (r4h != null) {
            R4H.A03(r4h);
            r4h.A04.Btj();
            InterfaceC56033Ruf interfaceC56033Ruf = ((C51678OxX) R7L.A00(r4h.A06.A00())).A0i;
            if (interfaceC56033Ruf != null && interfaceC56033Ruf.isConnected()) {
                R4H.A04(r4h);
            }
            if (C18N.A1X(C1CO.A08(), 36313587711942055L)) {
                C52834PuD c52834PuD = r4h.A06;
                QKn qKn = c52834PuD.A04;
                Integer num = qKn.A06;
                Integer num2 = qKn.A05;
                if (num != C0RG.A01 || num2 == null) {
                    return;
                }
                c52834PuD.A00().A09(num2.intValue());
                qKn.A05 = null;
            }
        }
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bst(String str, String str2) {
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsx() {
        R4H r4h = (R4H) this.A00.get();
        if (r4h != null) {
            R4H.A03(r4h);
            InterfaceC56033Ruf interfaceC56033Ruf = ((C51678OxX) R7L.A00(r4h.A06.A00())).A0i;
            if (interfaceC56033Ruf == null || !interfaceC56033Ruf.isConnected()) {
                return;
            }
            R4H.A04(r4h);
        }
    }
}
