package p000X;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public final class R21 implements InterfaceC22296AjJ {
    public final /* synthetic */ InterfaceC55791Rph A00;
    public final /* synthetic */ C52836PuF A01;
    public final /* synthetic */ boolean A02;

    public R21(InterfaceC55791Rph interfaceC55791Rph, C52836PuF c52836PuF, boolean z) {
        this.A01 = c52836PuF;
        this.A02 = z;
        this.A00 = interfaceC55791Rph;
    }

    @Override // p000X.InterfaceC22157Agl
    public void BtW(AbstractC52316PkX abstractC52316PkX) {
        C24750yX.A0G(abstractC52316PkX, 0);
        C18960nH.A0Q("OneCameraController", abstractC52316PkX, "PhotoCaptureCallback.onCaptureFailed");
        C54138Qq1.A03(this.A00, abstractC52316PkX);
    }

    @Override // p000X.InterfaceC22157Agl
    public void Bta() {
    }

    @Override // p000X.InterfaceC22296AjJ
    public void Btf(String str, Bitmap bitmap) {
        C24750yX.A0G(bitmap, 0);
        RTQ rtq = new RTQ(bitmap, this.A00, this.A02);
        C52836PuF c52836PuF = this.A01;
        C52886Pv8 c52886Pv8 = c52836PuF.A04;
        Q6E q6e = InterfaceC56157Rww.A00;
        c52886Pv8.A00.AfK(q6e);
        if (Thread.currentThread() == AbstractC36437HSs.A15()) {
            InterfaceC56103Rvt.A00(c52836PuF.A04.A00, q6e).post(rtq);
        } else {
            rtq.run();
        }
    }

    @Override // p000X.InterfaceC22157Agl
    public void Btj() {
    }
}
