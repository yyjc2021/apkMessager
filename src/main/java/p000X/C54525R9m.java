package p000X;

import android.view.Surface;

/* renamed from: X.R9m */
/* loaded from: classes10.dex */
public class C54525R9m implements InterfaceC56174RxE {
    public InterfaceC55870RrP[] A00;

    @Override // p000X.InterfaceC55870RrP
    public void CYZ(int i, int i2, int i3) {
        for (InterfaceC55870RrP interfaceC55870RrP : this.A00) {
            if (interfaceC55870RrP != null) {
                interfaceC55870RrP.CYZ(i, i2, i3);
            }
        }
    }

    @Override // p000X.InterfaceC55870RrP
    public void CYb(Surface surface) {
        for (InterfaceC55870RrP interfaceC55870RrP : this.A00) {
            if (interfaceC55870RrP != null) {
                interfaceC55870RrP.CYb(surface);
            }
        }
    }

    @Override // p000X.InterfaceC55870RrP
    public void CYf(Surface surface) {
        for (InterfaceC55870RrP interfaceC55870RrP : this.A00) {
            if (interfaceC55870RrP != null) {
                interfaceC55870RrP.CYf(surface);
            }
        }
    }

    @Override // p000X.InterfaceC55816RqC
    public void Ce9() {
        if (this instanceof C51839P5s) {
            for (InterfaceC55870RrP interfaceC55870RrP : ((C51839P5s) this).A00) {
                if (interfaceC55870RrP instanceof InterfaceC56175RxF) {
                    ((InterfaceC55816RqC) interfaceC55870RrP).Ce9();
                }
            }
            return;
        }
        for (InterfaceC55870RrP interfaceC55870RrP2 : this.A00) {
            if (interfaceC55870RrP2 instanceof InterfaceC56174RxE) {
                ((InterfaceC55816RqC) interfaceC55870RrP2).Ce9();
            }
        }
    }

    @Override // p000X.InterfaceC55816RqC
    public void CeG() {
        if (this instanceof C51839P5s) {
            for (InterfaceC55870RrP interfaceC55870RrP : ((C51839P5s) this).A00) {
                if (interfaceC55870RrP instanceof InterfaceC56175RxF) {
                    ((InterfaceC55816RqC) interfaceC55870RrP).CeG();
                }
            }
            return;
        }
        for (InterfaceC55870RrP interfaceC55870RrP2 : this.A00) {
            if (interfaceC55870RrP2 instanceof InterfaceC56174RxE) {
                ((InterfaceC55816RqC) interfaceC55870RrP2).CeG();
            }
        }
    }
}
