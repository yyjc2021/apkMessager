package com.facebook.rsys.transport.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC118495hp;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes4.dex */
public class SendMessageStats {
    public static InterfaceC881448s CONVERTER = new C187028r1(81);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        AbstractC118495hp.A00();
    }

    public SendMessageStats(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native SendMessageStats createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(short s, long j, long j2, long j3, boolean z, int i, String str, int i2, int i3, long j4, ChatdSendStats chatdSendStats);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SendMessageStats)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native short getAttemptsNumber();

    public native ChatdSendStats getChatdStats();

    public native long getEnqueueTimestampMs();

    public native int getErrorCode();

    public native String getErrorMessage();

    public native boolean getIsSuccess();

    public native int getNetworkType();

    public native long getOutBytesWritten();

    public native long getPublishTimestampMs();

    public native long getTimeSinceAppInitMs();

    public native int getTransportChannel();

    public native int hashCode();

    public native String toString();

    public SendMessageStats(short s, long j, long j2, long j3, boolean z, int i, String str, int i2, int i3, long j4, ChatdSendStats chatdSendStats) {
        Object objValueOf = Short.valueOf(s);
        if (objValueOf != null && (objValueOf = Long.valueOf(j)) != null && (objValueOf = Long.valueOf(j2)) != null && (objValueOf = Long.valueOf(j3)) != null && (objValueOf = Boolean.valueOf(z)) != null && (objValueOf = Integer.valueOf(i)) != null && (objValueOf = Integer.valueOf(i2)) != null && (objValueOf = Integer.valueOf(i3)) != null && (objValueOf = Long.valueOf(j4)) != null) {
            this.mNativeHolder = initNativeHolder(s, j, j2, j3, z, i, str, i2, i3, j4, chatdSendStats);
        } else {
            C1RM.A00(objValueOf);
            throw C0RU.createAndThrow();
        }
    }
}
