package com.facebook.rsys.raisehands.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C8OB;

/* loaded from: classes5.dex */
public abstract class RaiseHandsFeatureFactory {

    public final class CProxy extends RaiseHandsFeatureFactory {
        static {
            C8OB.A00();
        }

        public static native FeatureHolder create(RaiseHandsProxy raiseHandsProxy);

        public static native RaiseHandsFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
