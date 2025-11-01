package com.facebook.rsys.audio.frame.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.audio.frame.AudioFrameData;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC204629nQ;
import p000X.C187158rI;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class AudioFrame {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(0);

    public final class CProxy extends AudioFrame {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC204629nQ.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native AudioFrame createFrame(AudioFrameData audioFrameData, AudioFrameMetadata audioFrameMetadata);

        public static native AudioFrame createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof AudioFrame)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.audio.frame.gen.AudioFrame
        public native AudioFrameData getAudioData();

        @Override // com.facebook.rsys.audio.frame.gen.AudioFrame
        public native AudioFrameMetadata getMetadata();

        public native int hashCode();
    }

    public abstract AudioFrameData getAudioData();

    public abstract AudioFrameMetadata getMetadata();
}
