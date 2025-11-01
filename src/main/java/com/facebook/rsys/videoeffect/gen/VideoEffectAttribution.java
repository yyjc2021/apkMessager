package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectAttribution {
    public static InterfaceC881448s CONVERTER = S1J.A00(106);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectAttribution(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native VideoEffectAttribution createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(String str, String str2);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectAttribution)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native String getAttributorProfilePicUrl();

    public native String getAttributorUsername();

    public native int hashCode();

    public native String toString();

    public VideoEffectAttribution(String str, String str2) {
        C1RM.A00(str);
        C1RM.A00(str2);
        this.mNativeHolder = initNativeHolder(str, str2);
    }
}
