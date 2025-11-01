package p000X;

import com.facebook.smartcapture.facetracker.ARDeliveryFaceTrackerModelsProvider;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class NiG implements OTS {
    public final /* synthetic */ ARDeliveryFaceTrackerModelsProvider A00;
    public final /* synthetic */ CountDownLatch A01;
    public final /* synthetic */ AtomicReference A02;

    public NiG(ARDeliveryFaceTrackerModelsProvider aRDeliveryFaceTrackerModelsProvider, CountDownLatch countDownLatch, AtomicReference atomicReference) {
        this.A00 = aRDeliveryFaceTrackerModelsProvider;
        this.A02 = atomicReference;
        this.A01 = countDownLatch;
    }

    @Override // p000X.OTS
    public final void CFa(NjK njK) {
        C24750yX.A0G(njK, 0);
        ARDeliveryFaceTrackerModelsProvider aRDeliveryFaceTrackerModelsProvider = this.A00;
        njK.A03(new NiE(aRDeliveryFaceTrackerModelsProvider, this.A01, this.A02), C24750yX.A07(aRDeliveryFaceTrackerModelsProvider.A00), true);
    }
}
