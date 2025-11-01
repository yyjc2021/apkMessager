package p000X;

import android.os.Looper;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RHG implements InterfaceC56091Rvg {
    @Override // p000X.InterfaceC56091Rvg
    public InterfaceC55890Rrr A3u(C132756Mc c132756Mc, QRm qRm) {
        if (c132756Mc.A0T == null) {
            return null;
        }
        Pk6 pk6 = new Pk6();
        pk6.reason = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C52134Pci c52134Pci = new C52134Pci(pk6);
        c52134Pci.errorCode = 6001;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        RHC rhc = new RHC();
        rhc.A00 = c52134Pci;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rhc;
    }

    @Override // p000X.InterfaceC56091Rvg
    public int Ah6(C132756Mc c132756Mc) {
        return c132756Mc.A0T != null ? 1 : 0;
    }

    @Override // p000X.InterfaceC56091Rvg
    public /* synthetic */ InterfaceC56072RvM CiB(C132756Mc c132756Mc, QRm qRm) {
        return InterfaceC56072RvM.A00;
    }

    @Override // p000X.InterfaceC56091Rvg
    public /* synthetic */ void CiR() {
    }

    @Override // p000X.InterfaceC56091Rvg
    public void D33(Looper looper, QQp qQp) {
    }

    @Override // p000X.InterfaceC56091Rvg
    public /* synthetic */ void release() {
    }
}
