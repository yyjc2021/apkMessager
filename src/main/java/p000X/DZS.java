package p000X;

import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInputMode;

/* loaded from: classes6.dex */
public final class DZS implements InterfaceC60152UAw {
    public final /* synthetic */ DXL A00;
    public final /* synthetic */ C4H5 A01;

    public DZS(DXL dxl, C4H5 c4h5) {
        this.A01 = c4h5;
        this.A00 = dxl;
    }

    @Override // p000X.InterfaceC60152UAw
    public void Bw4() {
        this.A00.A04.C5s(false, 0);
    }

    @Override // p000X.InterfaceC60152UAw
    public void BwB() {
        this.A01.ARf(DrawerExpandStatusChangedEvent.A03);
    }

    @Override // p000X.InterfaceC60152UAw
    public void C44() {
        this.A01.ARf(DrawerExpandStatusChangedEvent.A04);
    }

    @Override // p000X.InterfaceC60152UAw
    public void C8K(int i) {
        this.A00.A04.C26(i);
    }

    @Override // p000X.InterfaceC60152UAw
    public void CIV(int i) {
        this.A00.A04.C5s(true, i);
    }

    @Override // p000X.InterfaceC60152UAw
    public void CLj(boolean z) {
        this.A00.A04.CLn(z);
    }

    @Override // p000X.InterfaceC60152UAw
    public void CQb(boolean z) {
        if (z) {
            return;
        }
        this.A01.ARf(new UpdateSoftInputMode(48));
    }
}
