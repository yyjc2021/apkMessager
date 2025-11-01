package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class NiJ implements OTU {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C48015Ms7 A01;
    public final /* synthetic */ AtomicReference A02;

    public NiJ(C48015Ms7 c48015Ms7, AtomicReference atomicReference, int i) {
        this.A01 = c48015Ms7;
        this.A00 = i;
        this.A02 = atomicReference;
    }

    @Override // p000X.OTU
    public boolean cancel() {
        OTU otu;
        QuickPerformanceLogger quickPerformanceLogger = this.A01.A02;
        int i = this.A00;
        if (quickPerformanceLogger.isMarkerOn(22414396, i)) {
            quickPerformanceLogger.markerEnd(22414396, i, (short) 4);
        }
        AtomicReference atomicReference = this.A02;
        return (atomicReference.get() == null || (otu = (OTU) atomicReference.get()) == null || !otu.cancel()) ? false : true;
    }
}
