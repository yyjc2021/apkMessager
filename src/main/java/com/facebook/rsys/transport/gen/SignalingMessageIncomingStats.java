package com.facebook.rsys.transport.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.C0RU;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class SignalingMessageIncomingStats {
    public static InterfaceC881448s CONVERTER = S1J.A00(100);
    public static long sMcfTypeId;
    public final long receivedBytes;

    public SignalingMessageIncomingStats(long j) {
        Long lValueOf = Long.valueOf(j);
        if (lValueOf != null) {
            this.receivedBytes = j;
        } else {
            C1RM.A00(lValueOf);
            throw C0RU.createAndThrow();
        }
    }

    public static native SignalingMessageIncomingStats createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof SignalingMessageIncomingStats) && this.receivedBytes == ((SignalingMessageIncomingStats) obj).receivedBytes);
    }

    public int hashCode() {
        return 527 + C18O.A00(this.receivedBytes);
    }

    public String toString() {
        return AbstractC10760Rg.A0X("SignalingMessageIncomingStats{receivedBytes=", this.receivedBytes, "}");
    }
}
