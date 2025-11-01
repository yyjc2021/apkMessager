package p000X;

import androidx.media3.common.Timeline;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RHL implements InterfaceC56197Rxy {
    public final /* synthetic */ RHR A00;

    public RHL(RHR rhr) {
        this.A00 = rhr;
    }

    @Override // p000X.InterfaceC55768Rp3
    public /* bridge */ /* synthetic */ void ByK() {
        QK7 qk7 = this.A00.A03.A04;
        C53859QhW c53859QhW = QK7.A05;
        qk7.A01.Bmx(3).A01();
    }

    @Override // p000X.InterfaceC56197Rxy
    public void CM3(InterfaceC56198Rxz interfaceC56198Rxz) {
        C54134Qpx c54134Qpx = this.A00.A03;
        QK7 qk7 = c54134Qpx.A04;
        C53859QhW c53859QhW = QK7.A05;
        C53409QGa c53409QGa = qk7.A02;
        C53748QaF c53748QaFBKg = interfaceC56198Rxz.BKg();
        Timeline timeline = c54134Qpx.A00;
        AbstractC116205dI.A01(timeline);
        C54716RJx c54716RJx = c53409QGa.A00;
        synchronized (c54716RJx.A05) {
            SettableFuture settableFuture = c54716RJx.A02;
            AbstractC116205dI.A01(settableFuture);
            PoM poM = new PoM();
            poM.A01 = c53748QaFBKg;
            poM.A00 = timeline;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            settableFuture.set(poM);
        }
        qk7.A01.Bmx(4).A01();
    }
}
