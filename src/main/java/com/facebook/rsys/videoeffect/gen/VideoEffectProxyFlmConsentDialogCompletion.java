package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.T81;

/* loaded from: classes10.dex */
public abstract class VideoEffectProxyFlmConsentDialogCompletion {

    public final class CProxy extends VideoEffectProxyFlmConsentDialogCompletion {
        public final NativeHolder mNativeHolder;

        static {
            T81.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native VideoEffectProxyFlmConsentDialogCompletion createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof VideoEffectProxyFlmConsentDialogCompletion)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.videoeffect.gen.VideoEffectProxyFlmConsentDialogCompletion
        public native void flmConsentFlowComplete(boolean z, Integer num);

        public native int hashCode();
    }

    public abstract void flmConsentFlowComplete(boolean z, Integer num);
}
