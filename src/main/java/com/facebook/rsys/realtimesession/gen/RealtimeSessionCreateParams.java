package com.facebook.rsys.realtimesession.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC22364AkP;
import p000X.AnonymousClass001;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class RealtimeSessionCreateParams {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(32);
    public static long sMcfTypeId;
    public final boolean e2ee;
    public final boolean isCritical;
    public final int peerMode;
    public final long peerTimeoutMs;
    public final String topic;

    public RealtimeSessionCreateParams(String str, int i, long j, boolean z, boolean z2) {
        AbstractC165627oS.A1Q(str, i);
        AbstractC165627oS.A1S(Long.valueOf(j), z);
        AbstractC165607oQ.A1W(z2);
        this.topic = str;
        this.peerMode = i;
        this.peerTimeoutMs = j;
        this.e2ee = z;
        this.isCritical = z2;
    }

    public static native RealtimeSessionCreateParams createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RealtimeSessionCreateParams) {
                RealtimeSessionCreateParams realtimeSessionCreateParams = (RealtimeSessionCreateParams) obj;
                if (!this.topic.equals(realtimeSessionCreateParams.topic) || this.peerMode != realtimeSessionCreateParams.peerMode || this.peerTimeoutMs != realtimeSessionCreateParams.peerTimeoutMs || this.e2ee != realtimeSessionCreateParams.e2ee || this.isCritical != realtimeSessionCreateParams.isCritical) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC22364AkP.A00(this.peerTimeoutMs, (AnonymousClass001.A04(this.topic, 527) + this.peerMode) * 31) + (this.e2ee ? 1 : 0)) * 31) + (this.isCritical ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RealtimeSessionCreateParams{topic=");
        sbA0k.append(this.topic);
        sbA0k.append(",peerMode=");
        sbA0k.append(this.peerMode);
        sbA0k.append(",peerTimeoutMs=");
        sbA0k.append(this.peerTimeoutMs);
        sbA0k.append(",e2ee=");
        sbA0k.append(this.e2ee);
        sbA0k.append(",isCritical=");
        return AbstractC165647oU.A0c(sbA0k, this.isCritical);
    }
}
