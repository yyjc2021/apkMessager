package com.facebook.rsys.audio.frame.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.AbstractC165647oU;
import p000X.AbstractC204629nQ;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class AudioFrameDetails {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(3);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        AbstractC204629nQ.A00();
    }

    public AudioFrameDetails(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native AudioFrameDetails createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(int i, long j, long j2, short s, short s2, byte b, long j3, Long l, long j4, long j5, long j6, ArrayList arrayList, Long l2);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AudioFrameDetails)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native Long getAbsoluteCaptureTimestampMs();

    public native long getArrivalTimeUs();

    public native short getChannelLayout();

    public native ArrayList getCsrcs();

    public native long getElapsedTimeMs();

    public native long getEndDecodingTimeUs();

    public native Long getLocalCaptureClockOffsetMs();

    public native long getNtpTimeMs();

    public native long getProfileTimestampMs();

    public native short getSpeechType();

    public native long getSyncBufferSizeUs();

    public native int getTimestamp();

    public native byte getVadActivity();

    public native int hashCode();

    public native String toString();

    public AudioFrameDetails(int i, long j, long j2, short s, short s2, byte b, long j3, Long l, long j4, long j5, long j6, ArrayList arrayList, Long l2) {
        C1RM.A00(Integer.valueOf(i));
        AbstractC165647oU.A0m(j, j2);
        C1RM.A00(Short.valueOf(s));
        C1RM.A00(Short.valueOf(s2));
        C1RM.A00(Byte.valueOf(b));
        AbstractC165647oU.A0m(j3, j4);
        AbstractC165647oU.A0m(j5, j6);
        C1RM.A00(arrayList);
        this.mNativeHolder = initNativeHolder(i, j, j2, s, s2, b, j3, l, j4, j5, j6, arrayList, l2);
    }
}
