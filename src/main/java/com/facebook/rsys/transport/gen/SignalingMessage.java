package com.facebook.rsys.transport.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Arrays;
import p000X.AAP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes4.dex */
public class SignalingMessage {
    public static InterfaceC881448s CONVERTER = new AAP(0);
    public static long sMcfTypeId;
    public final boolean disableInlineProcessing;
    public final McfReference extraContext;
    public final SignalingMessageIncomingStats incomingStats;
    public final boolean isRetryableMessage;
    public final int messageRetryThreshold;
    public final MetricIdentifiers metricIdentifiers;
    public final byte[] payload;
    public final int signalingProtocol;
    public final int transportChannel;

    public SignalingMessage(int i, int i2, MetricIdentifiers metricIdentifiers, byte[] bArr, McfReference mcfReference, SignalingMessageIncomingStats signalingMessageIncomingStats, boolean z, boolean z2, int i3) {
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null || (objValueOf = Integer.valueOf(i2)) == null) {
            C1RM.A00(objValueOf);
        } else if (metricIdentifiers == null) {
            C1RM.A00(metricIdentifiers);
        } else if (bArr != null) {
            objValueOf = Boolean.valueOf(z);
            if (objValueOf != null && (objValueOf = Boolean.valueOf(z2)) != null && (objValueOf = Integer.valueOf(i3)) != null) {
                this.signalingProtocol = i;
                this.transportChannel = i2;
                this.metricIdentifiers = metricIdentifiers;
                this.payload = bArr;
                this.extraContext = mcfReference;
                this.incomingStats = signalingMessageIncomingStats;
                this.disableInlineProcessing = z;
                this.isRetryableMessage = z2;
                this.messageRetryThreshold = i3;
                return;
            }
            C1RM.A00(objValueOf);
        } else {
            C1RM.A00(bArr);
        }
        throw C0RU.createAndThrow();
    }

    public static native SignalingMessage createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SignalingMessage) {
                SignalingMessage signalingMessage = (SignalingMessage) obj;
                if (this.signalingProtocol == signalingMessage.signalingProtocol && this.transportChannel == signalingMessage.transportChannel && this.metricIdentifiers.equals(signalingMessage.metricIdentifiers) && Arrays.equals(this.payload, signalingMessage.payload)) {
                    McfReference mcfReference = this.extraContext;
                    McfReference mcfReference2 = signalingMessage.extraContext;
                    if (mcfReference != null ? mcfReference.equals(mcfReference2) : mcfReference2 == null) {
                        SignalingMessageIncomingStats signalingMessageIncomingStats = this.incomingStats;
                        SignalingMessageIncomingStats signalingMessageIncomingStats2 = signalingMessage.incomingStats;
                        if (signalingMessageIncomingStats == null) {
                            if (signalingMessageIncomingStats2 != null) {
                                return false;
                            }
                        } else if (signalingMessageIncomingStats.equals(signalingMessageIncomingStats2)) {
                        }
                        if (this.disableInlineProcessing != signalingMessage.disableInlineProcessing || this.isRetryableMessage != signalingMessage.isRetryableMessage || this.messageRetryThreshold != signalingMessage.messageRetryThreshold) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((AnonymousClass002.A03(this.metricIdentifiers, (((527 + this.signalingProtocol) * 31) + this.transportChannel) * 31) + Arrays.hashCode(this.payload)) * 31) + AnonymousClass001.A00(this.extraContext)) * 31) + AbstractC93734aB.A02(this.incomingStats)) * 31) + (this.disableInlineProcessing ? 1 : 0)) * 31) + (this.isRetryableMessage ? 1 : 0)) * 31) + this.messageRetryThreshold;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SignalingMessage{signalingProtocol=");
        sbA0k.append(this.signalingProtocol);
        sbA0k.append(",transportChannel=");
        sbA0k.append(this.transportChannel);
        sbA0k.append(",metricIdentifiers=");
        sbA0k.append(this.metricIdentifiers);
        sbA0k.append(",payload=");
        sbA0k.append(this.payload);
        sbA0k.append(",extraContext=");
        sbA0k.append(this.extraContext);
        sbA0k.append(",incomingStats=");
        sbA0k.append(this.incomingStats);
        sbA0k.append(",disableInlineProcessing=");
        sbA0k.append(this.disableInlineProcessing);
        sbA0k.append(",isRetryableMessage=");
        sbA0k.append(this.isRetryableMessage);
        sbA0k.append(",messageRetryThreshold=");
        sbA0k.append(this.messageRetryThreshold);
        return C18O.A0n(sbA0k);
    }
}
