package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC56225RyY;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectPeerEffectModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(110);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectPeerEffectModel(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native VideoEffectPeerEffectModel createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(String str, long j);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectPeerEffectModel)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native long getEffectId();

    public native String getUserId();

    public native int hashCode();

    public native String toString();

    public VideoEffectPeerEffectModel(String str, long j) {
        C1RM.A00(str);
        AbstractC56225RyY.A16(j);
        this.mNativeHolder = initNativeHolder(str, j);
    }
}
