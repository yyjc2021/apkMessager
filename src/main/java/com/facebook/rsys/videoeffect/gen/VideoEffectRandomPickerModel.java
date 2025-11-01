package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC165647oU;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectRandomPickerModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(112);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectRandomPickerModel(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native VideoEffectRandomPickerModel createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(long j, long j2);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectRandomPickerModel)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native long getRandomGroupEffectId();

    public native long getRandomSoloEffectId();

    public native int hashCode();

    public native String toString();

    public VideoEffectRandomPickerModel(long j, long j2) {
        AbstractC165647oU.A0m(j, j2);
        this.mNativeHolder = initNativeHolder(j, j2);
    }
}
