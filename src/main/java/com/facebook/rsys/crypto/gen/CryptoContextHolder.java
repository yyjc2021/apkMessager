package com.facebook.rsys.crypto.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.C8S0;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CryptoContextHolder {
    public static InterfaceC881448s CONVERTER = new C187028r1(33);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        C8S0.A00();
    }

    public CryptoContextHolder(McfReference mcfReference) {
        C1RM.A00(mcfReference);
        this.mNativeHolder = initNativeHolder(mcfReference);
    }

    public static native CryptoContextHolder createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(McfReference mcfReference);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CryptoContextHolder)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native McfReference getContext();

    public native int hashCode();

    public native String toString();

    public CryptoContextHolder(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }
}
