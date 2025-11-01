package com.facebook.rsys.transport.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC118495hp;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes4.dex */
public class StatusUpdate {
    public static InterfaceC881448s CONVERTER = new C187028r1(82);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        AbstractC118495hp.A00();
    }

    public StatusUpdate(int i) {
        C1RM.A00(Integer.valueOf(i));
        this.mNativeHolder = initNativeHolder(i);
    }

    public static native StatusUpdate createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(int i);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof StatusUpdate)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native int getSessionsCount();

    public native int hashCode();

    public native String toString();

    public StatusUpdate(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }
}
