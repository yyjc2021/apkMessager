package com.facebook.rsys.reactions.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C8OI;

/* loaded from: classes5.dex */
public abstract class ReactionsFeatureFactory {

    public final class CProxy extends ReactionsFeatureFactory {
        static {
            C8OI.A00();
        }

        public static native FeatureHolder create(ReactionsProxy reactionsProxy);

        public static native ReactionsFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
