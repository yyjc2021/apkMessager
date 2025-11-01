package com.facebook.rsys.videoescalation.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.T82;

/* loaded from: classes11.dex */
public abstract class VideoEscalationFeatureFactory {

    public final class CProxy extends VideoEscalationFeatureFactory {
        static {
            T82.A00();
        }

        public static native FeatureHolder create();

        public static native VideoEscalationFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
