package com.facebook.rsys.mediastats.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C8Pb;

/* loaded from: classes5.dex */
public abstract class MediaStatsFeatureFactory {

    public final class CProxy extends MediaStatsFeatureFactory {
        static {
            C8Pb.A00();
        }

        public static native FeatureHolder create();

        public static native MediaStatsFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
