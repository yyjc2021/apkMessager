package com.facebook.rsys.cowatchad.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public abstract class CowatchAdStoreAdInsertionPointsCompletion {
    public static InterfaceC881448s CONVERTER = S1J.A00(37);

    public final class CProxy extends CowatchAdStoreAdInsertionPointsCompletion {
        public static long A00;
        public final NativeHolder mNativeHolder;

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native CowatchAdStoreAdInsertionPointsCompletion createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof CowatchAdStoreAdInsertionPointsCompletion)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.cowatchad.gen.CowatchAdStoreAdInsertionPointsCompletion
        public native void retrievalComplete(String str, ArrayList arrayList);
    }

    public abstract void retrievalComplete(String str, ArrayList arrayList);
}
