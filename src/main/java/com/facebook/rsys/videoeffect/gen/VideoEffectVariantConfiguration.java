package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectVariantConfiguration {
    public static InterfaceC881448s CONVERTER = S1J.A00(114);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectVariantConfiguration(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native VideoEffectVariantConfiguration createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(ArrayList arrayList, int i);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectVariantConfiguration)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native int getSelectedIdx();

    public native ArrayList getVariants();

    public native int hashCode();

    public native String toString();

    public VideoEffectVariantConfiguration(ArrayList arrayList, int i) {
        AbstractC165627oS.A1Q(arrayList, i);
        this.mNativeHolder = initNativeHolder(arrayList, i);
    }
}
