package com.facebook.rsys.audio.frame.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC165627oS;
import p000X.AbstractC204629nQ;
import p000X.C187028r1;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class AudioFrameMetadata {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(4);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        AbstractC204629nQ.A00();
    }

    public AudioFrameMetadata(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native AudioFrameMetadata createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(int i, int i2, int i3, boolean z, AudioFrameDetails audioFrameDetails);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AudioFrameMetadata)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native AudioFrameDetails getDetails();

    public native boolean getIsMuted();

    public native int getNumberOfChannels();

    public native int getNumberOfSamples();

    public native int getSampleRate();

    public native int hashCode();

    public native String toString();

    public AudioFrameMetadata(int i, int i2, int i3, boolean z, AudioFrameDetails audioFrameDetails) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        AbstractC165627oS.A1S(Integer.valueOf(i3), z);
        this.mNativeHolder = initNativeHolder(i, i2, i3, z, audioFrameDetails);
    }
}
