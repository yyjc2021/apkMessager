package com.facebook.rsys.transport.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC118495hp;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes4.dex */
public class SendMessageAttemptStats {
    public static InterfaceC881448s CONVERTER = new C187028r1(80);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        AbstractC118495hp.A00();
    }

    public SendMessageAttemptStats(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native SendMessageAttemptStats createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(short s, long j, int i, int i2, int i3, int i4, long j2, ChatdSendStats chatdSendStats);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SendMessageAttemptStats)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native short getAttemptsNumber();

    public native ChatdSendStats getChatdStats();

    public native int getNetworkType();

    public native long getOutBytesWritten();

    public native int getResult();

    public native long getTimeSinceAppInitMs();

    public native int getTransportChannel();

    public native int getTransportState();

    public native int hashCode();

    public native String toString();

    public SendMessageAttemptStats(short s, long j, int i, int i2, int i3, int i4, long j2, ChatdSendStats chatdSendStats) {
        Object objValueOf = Short.valueOf(s);
        if (objValueOf != null && (objValueOf = Long.valueOf(j)) != null && (objValueOf = Integer.valueOf(i)) != null && (objValueOf = Integer.valueOf(i2)) != null && (objValueOf = Integer.valueOf(i3)) != null && (objValueOf = Integer.valueOf(i4)) != null && (objValueOf = Long.valueOf(j2)) != null) {
            this.mNativeHolder = initNativeHolder(s, j, i, i2, i3, i4, j2, chatdSendStats);
        } else {
            C1RM.A00(objValueOf);
            throw C0RU.createAndThrow();
        }
    }
}
