package p000X;

import com.facebook.cameracore.ardelivery.model.ModelPathsHolder;
import com.facebook.cameracore.ardelivery.model.XplatAssetType;
import com.facebook.smartcapture.facetracker.ARDeliveryFaceTrackerModelsProvider;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NiE implements OTR {
    public final /* synthetic */ ARDeliveryFaceTrackerModelsProvider A00;
    public final /* synthetic */ CountDownLatch A01;
    public final /* synthetic */ AtomicReference A02;

    public NiE(ARDeliveryFaceTrackerModelsProvider aRDeliveryFaceTrackerModelsProvider, CountDownLatch countDownLatch, AtomicReference atomicReference) {
        this.A00 = aRDeliveryFaceTrackerModelsProvider;
        this.A02 = atomicReference;
        this.A01 = countDownLatch;
    }

    @Override // p000X.OTR
    public final void BwO(C48303Myv c48303Myv, Exception exc) {
        ModelPathsHolder modelPathsHolder;
        MRT mrt;
        ImmutableMap immutableMapCopyOf;
        if (c48303Myv != null) {
            try {
                modelPathsHolder = (ModelPathsHolder) c48303Myv.A00.get(this.A00.A00);
            } finally {
                this.A01.countDown();
            }
        } else {
            modelPathsHolder = null;
        }
        AtomicReference atomicReference = this.A02;
        if (modelPathsHolder == null) {
            immutableMapCopyOf = null;
            mrt = new MRT();
            mrt.A00 = exc;
        } else {
            XplatAssetType xplatAssetType = this.A00.A00.getXplatAssetType();
            int iOrdinal = xplatAssetType.ordinal();
            if (iOrdinal == 7) {
                HashMap mapA00 = AbstractC201829hx.A00(modelPathsHolder);
                mrt = new MRT();
                mrt.A00 = null;
                immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA00);
            } else if (iOrdinal != 14) {
                immutableMapCopyOf = null;
                C46675MLd c46675MLd = new C46675MLd(C18N.A0x(Locale.US, "Unsupported model asset type (CppValue: %d)", Arrays.copyOf(new Object[]{Integer.valueOf(xplatAssetType.getValue())}, 1)), null);
                mrt = new MRT();
                mrt.A00 = c46675MLd;
            } else {
                String modelPath = modelPathsHolder.getModelPath(C9ZA.A0e);
                C24750yX.A0F(modelPath);
                Map mapA0x = C18O.A0x("model", modelPath);
                mrt = new MRT();
                mrt.A00 = null;
                immutableMapCopyOf = ImmutableMap.copyOf(mapA0x);
            }
        }
        mrt.A01 = immutableMapCopyOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        atomicReference.set(mrt);
    }
}
