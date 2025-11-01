package com.facebook.rsys.voiceads.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC53304QBj;

/* loaded from: classes10.dex */
public abstract class VoiceAdsFeatureFactory {

    public final class CProxy extends VoiceAdsFeatureFactory {
        static {
            AbstractC53304QBj.A00();
        }

        public static native FeatureHolder create(AdContext adContext);

        public static native VoiceAdsFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
