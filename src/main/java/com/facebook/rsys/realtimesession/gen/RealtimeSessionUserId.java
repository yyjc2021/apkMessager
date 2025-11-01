package com.facebook.rsys.realtimesession.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass002;

/* loaded from: classes10.dex */
public class RealtimeSessionUserId {
    public final long nodeId;
    public final long userId;

    public RealtimeSessionUserId(long j, long j2) {
        AbstractC165647oU.A0m(j, j2);
        this.userId = j;
        this.nodeId = j2;
    }

    public static native RealtimeSessionUserId createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RealtimeSessionUserId) {
                RealtimeSessionUserId realtimeSessionUserId = (RealtimeSessionUserId) obj;
                if (this.userId != realtimeSessionUserId.userId || this.nodeId != realtimeSessionUserId.nodeId) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.nodeId, AnonymousClass002.A01(this.userId, 527));
    }

    public String toString() {
        return AbstractC10760Rg.A0w("RealtimeSessionUserId{userId=", ",nodeId=", "}", this.userId, this.nodeId);
    }
}
