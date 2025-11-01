package com.facebook.rsys.audio.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.audio.frame.gen.AudioFrame;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.C187158rI;
import p000X.C8Sa;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class AudioApi {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(1);

    public final class CProxy extends AudioApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            C8Sa.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native AudioApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native void addSink(String str, int i, AudioSourceSink audioSourceSink);

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native void enableAudio(ArrayList arrayList);

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native void enableNoiseSuppression(boolean z);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof AudioApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native AudioFrame getAudioFrame(String str, int i, int i2, int i3);

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native AudioFrame getAudioFrameFromServiceStream(String str, int i, int i2);

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native int getAudioLevel(String str, int i);

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native void handleEncodedPacket(AudioEncodedPacket audioEncodedPacket);

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native void handleEncodedPacketData(byte[] bArr, short s, int i);

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native void handleFrame(AudioFrame audioFrame);

        public native int hashCode();

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native void removeSink(String str, int i, AudioSourceSink audioSourceSink);

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native void resetNsAecAlgorithms();

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native void setCodec(int i, String str);

        @Override // com.facebook.rsys.audio.gen.AudioApi
        public native void setPlaybackVolumeDeprecated(ArrayList arrayList);
    }

    public abstract void addSink(String str, int i, AudioSourceSink audioSourceSink);

    public abstract void enableAudio(ArrayList arrayList);

    public abstract void enableNoiseSuppression(boolean z);

    public abstract AudioFrame getAudioFrame(String str, int i, int i2, int i3);

    public abstract AudioFrame getAudioFrameFromServiceStream(String str, int i, int i2);

    public abstract int getAudioLevel(String str, int i);

    public abstract void handleEncodedPacket(AudioEncodedPacket audioEncodedPacket);

    public abstract void handleEncodedPacketData(byte[] bArr, short s, int i);

    public abstract void handleFrame(AudioFrame audioFrame);

    public abstract void removeSink(String str, int i, AudioSourceSink audioSourceSink);

    public abstract void resetNsAecAlgorithms();

    public abstract void setCodec(int i, String str);

    public abstract void setPlaybackVolumeDeprecated(ArrayList arrayList);
}
