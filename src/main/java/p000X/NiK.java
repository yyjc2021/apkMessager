package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes9.dex */
public final class NiK implements OTU {
    public final /* synthetic */ int A00;
    public final /* synthetic */ OTU A01;
    public final /* synthetic */ NjK A02;
    public final /* synthetic */ C48168MvA A03;
    public final /* synthetic */ C0CN A04;

    public NiK(OTU otu, NjK njK, C48168MvA c48168MvA, C0CN c0cn, int i) {
        this.A02 = njK;
        this.A03 = c48168MvA;
        this.A04 = c0cn;
        this.A00 = i;
        this.A01 = otu;
    }

    @Override // p000X.OTU
    public boolean cancel() {
        NjK njK = this.A02;
        C48089MtR c48089MtR = njK.A03;
        C48168MvA c48168MvA = this.A03;
        C48089MtR.A00(c48089MtR);
        InterfaceC22251AiW interfaceC22251AiW = c48089MtR.A02;
        if (interfaceC22251AiW != null) {
            interfaceC22251AiW.endCancel(interfaceC22251AiW.getInstanceIdWithString(16321564, c48168MvA.A00), "ARD Fetch Canceled");
        }
        QuickPerformanceLogger quickPerformanceLogger = njK.A0B;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(404361354, this.A04.element, (short) 4);
            quickPerformanceLogger.markerEnd(404359357, this.A00, (short) 4);
        }
        return this.A01.cancel();
    }
}
