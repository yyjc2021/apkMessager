package com.facebook.rsys.tslog.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC185778oW;

/* loaded from: classes5.dex */
public abstract class TslogProxy {

    public final class CProxy extends TslogProxy {
        public final NativeHolder mNativeHolder;

        static {
            AbstractC185778oW.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native TslogProxy createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof TslogProxy)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.tslog.gen.TslogProxy
        public native void setApi(TslogApi tslogApi);
    }

    public abstract void setApi(TslogApi tslogApi);
}
