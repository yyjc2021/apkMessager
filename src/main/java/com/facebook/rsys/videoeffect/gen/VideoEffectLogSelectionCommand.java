package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.C1RM;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectLogSelectionCommand {
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectLogSelectionCommand(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native VideoEffectLogSelectionCommand createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(Long l, String str, String str2, String str3);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectLogSelectionCommand)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native String getEffectCategory();

    public native Long getEffectId();

    public native String getEffectName();

    public native String getInitiatorId();

    public native int hashCode();

    public native String toString();

    public VideoEffectLogSelectionCommand(Long l, String str, String str2, String str3) {
        C1RM.A00(str);
        this.mNativeHolder = initNativeHolder(l, str, str2, str3);
    }
}
