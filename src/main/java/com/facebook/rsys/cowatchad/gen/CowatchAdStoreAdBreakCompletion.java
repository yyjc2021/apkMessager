package com.facebook.rsys.cowatchad.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public abstract class CowatchAdStoreAdBreakCompletion {
    public static InterfaceC881448s CONVERTER = S1J.A00(36);

    public final class CProxy extends CowatchAdStoreAdBreakCompletion {
        public static long A00;
        public final NativeHolder mNativeHolder;

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native CowatchAdStoreAdBreakCompletion createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof CowatchAdStoreAdBreakCompletion)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.cowatchad.gen.CowatchAdStoreAdBreakCompletion
        public native void retrievalComplete(CowatchAdBreak cowatchAdBreak);
    }

    public abstract void retrievalComplete(CowatchAdBreak cowatchAdBreak);
}
