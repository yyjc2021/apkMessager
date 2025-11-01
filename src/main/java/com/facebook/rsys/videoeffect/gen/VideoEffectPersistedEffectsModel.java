package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC165647oU;
import p000X.AbstractC56225RyY;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectPersistedEffectsModel {
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectPersistedEffectsModel(long j, long j2, long j3) {
        AbstractC165647oU.A0m(j, j2);
        AbstractC56225RyY.A16(j3);
        this.mNativeHolder = initNativeHolder(j, j2, j3);
    }

    public static native VideoEffectPersistedEffectsModel createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(long j, long j2, long j3);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectPersistedEffectsModel)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native long getBackgroundId();

    public native long getFilterId();

    public native long getTouchupId();

    public native int hashCode();

    public native String toString();

    public VideoEffectPersistedEffectsModel(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }
}
