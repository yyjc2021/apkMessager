package com.facebook.rsys.audio.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.audio.frame.gen.AudioFrame;
import com.facebook.simplejni.NativeHolder;
import p000X.C187158rI;
import p000X.C8Sa;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class AudioSourceSink {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(6);

    public final class CProxy extends AudioSourceSink {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            C8Sa.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native AudioSourceSink createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof AudioSourceSink)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.audio.gen.AudioSourceSink
        public native void onEncodedPacket(AudioEncodedPacket audioEncodedPacket);

        @Override // com.facebook.rsys.audio.gen.AudioSourceSink
        public native void onFrame(AudioFrame audioFrame);

        @Override // com.facebook.rsys.audio.gen.AudioSourceSink
        public native void onPositionUpdate(float f, float f2, float f3);
    }

    public abstract void onEncodedPacket(AudioEncodedPacket audioEncodedPacket);

    public abstract void onFrame(AudioFrame audioFrame);

    public abstract void onPositionUpdate(float f, float f2, float f3);
}
