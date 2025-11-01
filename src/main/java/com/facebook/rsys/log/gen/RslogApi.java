package com.facebook.rsys.log.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC184778ma;
import p000X.C187158rI;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class RslogApi {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(46);

    public final class CProxy extends RslogApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC184778ma.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native void consoleLog(int i, String str);

        public static native RslogApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof RslogApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.log.gen.RslogApi
        public native void flush();

        public native int hashCode();
    }

    public abstract void flush();
}
