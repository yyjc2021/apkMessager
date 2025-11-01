package p000X;

import android.view.Surface;

/* renamed from: X.P5s */
/* loaded from: classes10.dex */
public final class C51839P5s extends C54525R9m implements InterfaceC56175RxF {
    public InterfaceC55870RrP[] A00;

    @Override // p000X.InterfaceC56177RxH
    public void ByO() {
        for (InterfaceC55870RrP interfaceC55870RrP : this.A00) {
            if (interfaceC55870RrP instanceof InterfaceC56177RxH) {
                ((InterfaceC56177RxH) interfaceC55870RrP).ByO();
            }
        }
    }

    @Override // p000X.InterfaceC56177RxH
    public void ByP(Surface surface) {
        for (InterfaceC55870RrP interfaceC55870RrP : this.A00) {
            if (interfaceC55870RrP instanceof InterfaceC56177RxH) {
                ((InterfaceC56177RxH) interfaceC55870RrP).ByP(surface);
            }
        }
    }

    @Override // p000X.InterfaceC56177RxH
    public void ByQ(Exception exc) {
        for (InterfaceC55870RrP interfaceC55870RrP : this.A00) {
            if (interfaceC55870RrP instanceof InterfaceC56177RxH) {
                ((InterfaceC56177RxH) interfaceC55870RrP).ByQ(exc);
            }
        }
    }
}
