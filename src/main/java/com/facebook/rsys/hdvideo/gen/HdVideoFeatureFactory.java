package com.facebook.rsys.hdvideo.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C8P2;

/* loaded from: classes5.dex */
public abstract class HdVideoFeatureFactory {

    public final class CProxy extends HdVideoFeatureFactory {
        static {
            C8P2.A00();
        }

        public static native FeatureHolder create(HdVideoProxy hdVideoProxy);

        public static native HdVideoFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
