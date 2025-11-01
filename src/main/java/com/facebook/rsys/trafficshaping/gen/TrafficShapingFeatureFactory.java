package com.facebook.rsys.trafficshaping.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC176838Oz;
import p000X.C20050pB;
import p000X.C8RY;

/* loaded from: classes5.dex */
public abstract class TrafficShapingFeatureFactory {

    public final class CProxy extends TrafficShapingFeatureFactory {
        static {
            if (AbstractC176838Oz.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (C8RY.A00().A01()) {
                C20050pB.loadLibrary("rsystrafficshapingjniStaging");
            } else {
                C20050pB.loadLibrary("rsystrafficshapingjniLatest");
            }
            AbstractC176838Oz.A00 = true;
        }

        public static native FeatureHolder create(TrafficShapingProxy trafficShapingProxy);

        public static native TrafficShapingFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
