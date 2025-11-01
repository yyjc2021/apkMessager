package com.facebook.rsys.callmanager.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.Map;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.C8UP;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class ApiBag {
    public static InterfaceC881448s CONVERTER = new C187028r1(25);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        C8UP.A00();
    }

    public ApiBag(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native ApiBag createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(Map map, CallApi callApi);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ApiBag)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native Map getApis();

    public native CallApi getCall();

    public native int hashCode();

    public native String toString();

    public ApiBag(Map map, CallApi callApi) {
        C1RM.A00(map);
        C1RM.A00(callApi);
        this.mNativeHolder = initNativeHolder(map, callApi);
    }
}
