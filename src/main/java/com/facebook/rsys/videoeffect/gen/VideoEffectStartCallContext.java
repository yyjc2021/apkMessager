package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectStartCallContext {
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectStartCallContext(Long l) {
        this.mNativeHolder = initNativeHolder(l);
    }

    public static native VideoEffectStartCallContext createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(Long l);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectStartCallContext)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native Long getEffectId();

    public native int hashCode();

    public native String toString();

    public VideoEffectStartCallContext(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }
}
