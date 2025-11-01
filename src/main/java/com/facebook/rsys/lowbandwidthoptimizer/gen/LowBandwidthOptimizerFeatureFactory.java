package com.facebook.rsys.lowbandwidthoptimizer.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C20050pB;
import p000X.C8Ol;
import p000X.C8RY;

/* loaded from: classes5.dex */
public abstract class LowBandwidthOptimizerFeatureFactory {

    public final class CProxy extends LowBandwidthOptimizerFeatureFactory {
        static {
            if (C8Ol.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (C8RY.A00().A01()) {
                C20050pB.loadLibrary("rsyslowbandwidthoptimizerjniStaging");
            } else {
                C20050pB.loadLibrary("rsyslowbandwidthoptimizerjniLatest");
            }
            C8Ol.A00 = true;
        }

        public static native FeatureHolder create(FbAnalyticsProxy fbAnalyticsProxy);

        public static native LowBandwidthOptimizerFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
