package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectPrivacyModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(111);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectPrivacyModel(VideoEffectFlmConsentModel videoEffectFlmConsentModel) {
        this.mNativeHolder = initNativeHolder(videoEffectFlmConsentModel);
    }

    public static native VideoEffectPrivacyModel createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(VideoEffectFlmConsentModel videoEffectFlmConsentModel);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectPrivacyModel)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native VideoEffectFlmConsentModel getFlmConsentModel();

    public native int hashCode();

    public native String toString();

    public VideoEffectPrivacyModel(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }
}
