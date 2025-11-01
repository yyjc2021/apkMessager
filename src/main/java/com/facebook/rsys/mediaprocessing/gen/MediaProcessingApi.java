package com.facebook.rsys.mediaprocessing.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.video.gen.MediaProcessor;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC176818On;
import p000X.C187158rI;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class MediaProcessingApi {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(47);

    public final class CProxy extends MediaProcessingApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC176818On.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native MediaProcessingApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof MediaProcessingApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.mediaprocessing.gen.MediaProcessingApi
        public native void setReceiverMediaProcessor(MediaProcessor mediaProcessor);

        @Override // com.facebook.rsys.mediaprocessing.gen.MediaProcessingApi
        public native void setSenderMediaProcessor(MediaProcessor mediaProcessor);
    }

    public abstract void setReceiverMediaProcessor(MediaProcessor mediaProcessor);

    public abstract void setSenderMediaProcessor(MediaProcessor mediaProcessor);
}
