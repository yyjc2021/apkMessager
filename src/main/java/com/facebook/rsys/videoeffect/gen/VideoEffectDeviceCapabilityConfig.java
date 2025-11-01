package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC165627oS;
import p000X.AbstractC56225RyY;
import p000X.C1RM;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectDeviceCapabilityConfig {
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectDeviceCapabilityConfig(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native VideoEffectDeviceCapabilityConfig createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(float f, float f2, String str, int i, int i2);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectDeviceCapabilityConfig)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native String getCompressionType();

    public native float getInstructionImageSquareWidth();

    public native int getMaxSdkVersion();

    public native int getMinSdkVersion();

    public native float getThumbnailSquareWidth();

    public native int hashCode();

    public native String toString();

    public VideoEffectDeviceCapabilityConfig(float f, float f2, String str, int i, int i2) {
        C1RM.A00(Float.valueOf(f));
        C1RM.A00(Float.valueOf(f2));
        AbstractC165627oS.A1Q(str, i);
        AbstractC56225RyY.A15(i2);
        this.mNativeHolder = initNativeHolder(f, f2, str, i, i2);
    }
}
