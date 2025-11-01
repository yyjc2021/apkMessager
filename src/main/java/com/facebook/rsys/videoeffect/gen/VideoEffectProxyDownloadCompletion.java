package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.T81;

/* loaded from: classes10.dex */
public abstract class VideoEffectProxyDownloadCompletion {

    public final class CProxy extends VideoEffectProxyDownloadCompletion {
        public final NativeHolder mNativeHolder;

        static {
            T81.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native VideoEffectProxyDownloadCompletion createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        @Override // com.facebook.rsys.videoeffect.gen.VideoEffectProxyDownloadCompletion
        public native void downloadComplete(boolean z);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof VideoEffectProxyDownloadCompletion)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();
    }

    public abstract void downloadComplete(boolean z);
}
