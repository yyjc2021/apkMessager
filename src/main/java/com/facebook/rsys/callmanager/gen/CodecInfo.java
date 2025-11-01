package com.facebook.rsys.callmanager.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.C187028r1;
import p000X.C8UP;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CodecInfo {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(27);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        C8UP.A00();
    }

    public CodecInfo(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native CodecInfo createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(int i, int i2, long j, long j2);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CodecInfo)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native int getCodecName();

    public native int getContentType();

    public native long getMaxVersion();

    public native long getMinVersion();

    public native int hashCode();

    public native String toString();

    public CodecInfo(int i, int i2, long j, long j2) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        AbstractC165647oU.A0m(j, j2);
        this.mNativeHolder = initNativeHolder(i, i2, j, j2);
    }
}
