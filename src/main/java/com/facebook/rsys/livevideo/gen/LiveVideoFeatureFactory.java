package com.facebook.rsys.livevideo.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC58284T7v;

/* loaded from: classes10.dex */
public abstract class LiveVideoFeatureFactory {

    public final class CProxy extends LiveVideoFeatureFactory {
        static {
            AbstractC58284T7v.A00();
        }

        public static native FeatureHolder create(boolean z, LiveVideoProxy liveVideoProxy, LiveVideoStore liveVideoStore, LiveVideoLoggerProxy liveVideoLoggerProxy);

        public static native LiveVideoFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
