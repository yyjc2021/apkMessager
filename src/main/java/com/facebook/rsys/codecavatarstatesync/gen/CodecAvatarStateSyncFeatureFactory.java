package com.facebook.rsys.codecavatarstatesync.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC51288OpV;

/* loaded from: classes10.dex */
public abstract class CodecAvatarStateSyncFeatureFactory {

    public final class CProxy extends CodecAvatarStateSyncFeatureFactory {
        static {
            AbstractC51288OpV.A00();
        }

        public static native FeatureHolder create();

        public static native CodecAvatarStateSyncFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
