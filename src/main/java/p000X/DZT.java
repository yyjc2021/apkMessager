package p000X;

import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInputMode;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DZT implements InterfaceC60152UAw {
    public final /* synthetic */ C4H5 A00;
    public final /* synthetic */ C71Y A01;

    @NeverInline
    public DZT(C4H5 c4h5, C71Y c71y) {
        this.A00 = c4h5;
        this.A01 = c71y;
    }

    @Override // p000X.InterfaceC60152UAw
    public void Bw4() {
        this.A01.A02.C5s(false, 0);
    }

    @Override // p000X.InterfaceC60152UAw
    public void BwB() {
        this.A00.ARf(DrawerExpandStatusChangedEvent.A03);
    }

    @Override // p000X.InterfaceC60152UAw
    public void C44() {
        this.A00.ARf(DrawerExpandStatusChangedEvent.A04);
    }

    @Override // p000X.InterfaceC60152UAw
    public void C8K(int i) {
        this.A01.A02.C26(i);
    }

    @Override // p000X.InterfaceC60152UAw
    public void CIV(int i) {
        this.A01.A02.C5s(true, i);
    }

    @Override // p000X.InterfaceC60152UAw
    public void CLj(boolean z) {
        this.A01.A02.CLn(z);
    }

    @Override // p000X.InterfaceC60152UAw
    public void CQb(boolean z) {
        if (z) {
            return;
        }
        this.A00.ARf(new UpdateSoftInputMode(48));
    }
}
