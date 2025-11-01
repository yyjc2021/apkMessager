package com.facebook.rsys.networkinfo.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C8Oh;

/* loaded from: classes5.dex */
public abstract class NetworkInfoFeatureFactory {

    public final class CProxy extends NetworkInfoFeatureFactory {
        static {
            C8Oh.A00();
        }

        public static native FeatureHolder create(NetworkInfoProxy networkInfoProxy);

        public static native NetworkInfoFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
