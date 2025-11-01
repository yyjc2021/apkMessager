package com.facebook.rsys.callintent.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class IncomingCallInfo {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(23);
    public static long sMcfTypeId;
    public final CallMetadata callMetadata;
    public final Long incomingInviteServerTime;
    public final String incomingInviteTransactionId;
    public final McfReference messageContext;
    public final String receiverId;
    public final String sharedCallIdentifier;

    public IncomingCallInfo(String str, McfReference mcfReference, CallMetadata callMetadata, String str2, String str3, Long l) {
        C1RM.A00(str);
        C1RM.A00(str3);
        this.receiverId = str;
        this.messageContext = mcfReference;
        this.callMetadata = callMetadata;
        this.sharedCallIdentifier = str2;
        this.incomingInviteTransactionId = str3;
        this.incomingInviteServerTime = l;
    }

    public static native IncomingCallInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IncomingCallInfo) {
                IncomingCallInfo incomingCallInfo = (IncomingCallInfo) obj;
                if (this.receiverId.equals(incomingCallInfo.receiverId)) {
                    McfReference mcfReference = this.messageContext;
                    McfReference mcfReference2 = incomingCallInfo.messageContext;
                    if (mcfReference != null ? mcfReference.equals(mcfReference2) : mcfReference2 == null) {
                        CallMetadata callMetadata = this.callMetadata;
                        CallMetadata callMetadata2 = incomingCallInfo.callMetadata;
                        if (callMetadata == null) {
                            if (callMetadata2 != null) {
                                return false;
                            }
                        } else if (callMetadata.equals(callMetadata2)) {
                        }
                        String str = this.sharedCallIdentifier;
                        String str2 = incomingCallInfo.sharedCallIdentifier;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                        if (this.incomingInviteTransactionId.equals(incomingCallInfo.incomingInviteTransactionId)) {
                            Long l = this.incomingInviteServerTime;
                            Long l2 = incomingCallInfo.incomingInviteServerTime;
                            if (l == null) {
                                if (l2 != null) {
                                    return false;
                                }
                            } else if (l.equals(l2)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.incomingInviteTransactionId, (((((AnonymousClass001.A04(this.receiverId, 527) + AnonymousClass001.A00(this.messageContext)) * 31) + AnonymousClass001.A00(this.callMetadata)) * 31) + C18P.A05(this.sharedCallIdentifier)) * 31) + AbstractC93734aB.A02(this.incomingInviteServerTime);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IncomingCallInfo{receiverId=");
        sbA0k.append(this.receiverId);
        sbA0k.append(",messageContext=");
        sbA0k.append(this.messageContext);
        sbA0k.append(",callMetadata=");
        sbA0k.append(this.callMetadata);
        sbA0k.append(",sharedCallIdentifier=");
        sbA0k.append(this.sharedCallIdentifier);
        sbA0k.append(",incomingInviteTransactionId=");
        sbA0k.append(this.incomingInviteTransactionId);
        sbA0k.append(",incomingInviteServerTime=");
        return AbstractC165637oT.A0v(this.incomingInviteServerTime, sbA0k);
    }
}
