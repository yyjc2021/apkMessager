package com.facebook.rsys.mediaprocessing.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC176818On;

/* loaded from: classes5.dex */
public abstract class MediaProcessingFeatureFactory {

    public final class CProxy extends MediaProcessingFeatureFactory {
        static {
            AbstractC176818On.A00();
        }

        public static native FeatureHolder create();

        public static native MediaProcessingFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
