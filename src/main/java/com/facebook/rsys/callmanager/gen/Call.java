package com.facebook.rsys.callmanager.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.C187158rI;
import p000X.C8UP;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class Call {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(18);

    public final class CProxy extends Call {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            C8UP.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native Call createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof Call)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.callmanager.gen.Call
        public native ApiBag getApis();

        @Override // com.facebook.rsys.callmanager.gen.Call
        public native String getLocalCallId();

        public native int hashCode();
    }

    public abstract ApiBag getApis();

    public abstract String getLocalCallId();
}
