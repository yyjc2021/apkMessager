package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC56225RyY;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T81;

/* loaded from: classes11.dex */
public class PendingFetchEffectModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(103);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public PendingFetchEffectModel(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native PendingFetchEffectModel createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(long j, String str);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof PendingFetchEffectModel)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native String getCryptoHash();

    public native long getEffectId();

    public native int hashCode();

    public native String toString();

    public PendingFetchEffectModel(long j, String str) {
        AbstractC56225RyY.A16(j);
        this.mNativeHolder = initNativeHolder(j, str);
    }
}
