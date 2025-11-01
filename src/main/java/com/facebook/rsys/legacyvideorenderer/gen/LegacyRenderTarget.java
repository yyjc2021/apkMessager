package com.facebook.rsys.legacyvideorenderer.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.simplejni.NativeHolder;
import p000X.C187158rI;
import p000X.C8Pf;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class LegacyRenderTarget {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(44);

    public final class CProxy extends LegacyRenderTarget {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            C8Pf.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native LegacyRenderTarget createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof LegacyRenderTarget)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.legacyvideorenderer.gen.LegacyRenderTarget
        public native void handleFrame(RSVideoFrame rSVideoFrame);

        public native int hashCode();
    }

    public abstract void handleFrame(RSVideoFrame rSVideoFrame);
}
