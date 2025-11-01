package com.facebook.rsys.videoeffectcommunication.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC176788Nt;

/* loaded from: classes5.dex */
public abstract class VideoEffectCommunicationFeatureFactory {

    public final class CProxy extends VideoEffectCommunicationFeatureFactory {
        static {
            AbstractC176788Nt.A00();
        }

        public static native FeatureHolder create(boolean z, boolean z2, VideoEffectCommunicationProxy videoEffectCommunicationProxy);

        public static native VideoEffectCommunicationFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
