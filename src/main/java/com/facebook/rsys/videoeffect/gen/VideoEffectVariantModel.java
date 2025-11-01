package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC165627oS;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectVariantModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(115);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectVariantModel(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native VideoEffectVariantModel createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(VideoEffectVariantConfiguration videoEffectVariantConfiguration, boolean z);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectVariantModel)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native VideoEffectVariantConfiguration getConfiguration();

    public native boolean getVisible();

    public native int hashCode();

    public native String toString();

    public VideoEffectVariantModel(VideoEffectVariantConfiguration videoEffectVariantConfiguration, boolean z) {
        AbstractC165627oS.A1S(videoEffectVariantConfiguration, z);
        this.mNativeHolder = initNativeHolder(videoEffectVariantConfiguration, z);
    }
}
