package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.AbstractC56310S0c;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public abstract class CowatchFetchSuggestedContentQueueSuccessCallback {
    public static InterfaceC881448s CONVERTER = S1J.A00(23);

    public final class CProxy extends CowatchFetchSuggestedContentQueueSuccessCallback {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC56310S0c.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native CowatchFetchSuggestedContentQueueSuccessCallback createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof CowatchFetchSuggestedContentQueueSuccessCallback)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.cowatch.gen.CowatchFetchSuggestedContentQueueSuccessCallback
        public native void onSuccess(ArrayList arrayList);
    }

    public abstract void onSuccess(ArrayList arrayList);
}
