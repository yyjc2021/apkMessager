package com.facebook.rsys.videoeffect.gen;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.AbstractC165617oR;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectLicense {
    public static InterfaceC881448s CONVERTER = S1J.A00(MinidumpReader.MODULE_FULL_SIZE);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectLicense(String str, String str2, ArrayList arrayList) {
        AbstractC165617oR.A1Y(str, str2, arrayList);
        this.mNativeHolder = initNativeHolder(str, str2, arrayList);
    }

    public static native VideoEffectLicense createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(String str, String str2, ArrayList arrayList);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectLicense)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native ArrayList getAttributedAssets();

    public native String getName();

    public native String getUrl();

    public native int hashCode();

    public native String toString();

    public VideoEffectLicense(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }
}
