package com.facebook.rsys.wearabledevicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C8PA;

/* loaded from: classes5.dex */
public abstract class WearableDeviceStateFeatureFactory {

    public final class CProxy extends WearableDeviceStateFeatureFactory {
        static {
            C8PA.A00();
        }

        public static native FeatureHolder create(WearableDeviceStateProxy wearableDeviceStateProxy);

        public static native WearableDeviceStateFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
