package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC165627oS;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectSaveInfo {
    public static InterfaceC881448s CONVERTER = S1J.A00(113);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectSaveInfo(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native VideoEffectSaveInfo createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(int i, int i2);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectSaveInfo)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native int getSaveSortOrder();

    public native int getSaveState();

    public native int hashCode();

    public native String toString();

    public VideoEffectSaveInfo(int i, int i2) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        this.mNativeHolder = initNativeHolder(i, i2);
    }
}
