package com.facebook.rsys.transport.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC118495hp;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes4.dex */
public class ChatdSendStats {
    public static InterfaceC881448s CONVERTER = new C187028r1(79);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        AbstractC118495hp.A00();
    }

    public ChatdSendStats(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native ChatdSendStats createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(String str, long j, long j2, long j3, String str2, boolean z, int i);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ChatdSendStats)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native long getCatExpiryS();

    public native long getConnectionId();

    public native String getConnectionState();

    public native String getDisconnectFlags();

    public native boolean getIsRetryableMessage();

    public native long getLastConnectedTimeMs();

    public native int getMaxRetryCount();

    public native int hashCode();

    public native String toString();

    public ChatdSendStats(String str, long j, long j2, long j3, String str2, boolean z, int i) {
        if (str != null) {
            Object objValueOf = Long.valueOf(j);
            if (objValueOf != null && (objValueOf = Long.valueOf(j2)) != null && (objValueOf = Long.valueOf(j3)) != null) {
                if (str2 != null) {
                    objValueOf = Boolean.valueOf(z);
                    if (objValueOf != null && (objValueOf = Integer.valueOf(i)) != null) {
                        this.mNativeHolder = initNativeHolder(str, j, j2, j3, str2, z, i);
                        return;
                    }
                    C1RM.A00(objValueOf);
                } else {
                    C1RM.A00(str2);
                }
            } else {
                C1RM.A00(objValueOf);
            }
        } else {
            C1RM.A00(str);
        }
        throw C0RU.createAndThrow();
    }
}
