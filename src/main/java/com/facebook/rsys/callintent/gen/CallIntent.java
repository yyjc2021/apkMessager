package com.facebook.rsys.callintent.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.outgoingcallconfig.gen.OutgoingCallConfig;
import com.facebook.rsys.overlayconfigmanager.OverlayConfigManagerHolder;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CallIntent {
    public static InterfaceC881448s CONVERTER = new C187028r1(21);
    public static long sMcfTypeId;
    public final String appId;
    public final CallContext callContext;
    public final Long connectionId;
    public final String connectionLoggingId;
    public final IncomingCallInfo incomingCallInfo;
    public final String localCallId;
    public final OutgoingCallConfig outgoingCallConfig;
    public final OverlayConfigManagerHolder overlayConfigManager;
    public final Object signalingSessionHolder;

    public CallIntent(String str, String str2, CallContext callContext, OutgoingCallConfig outgoingCallConfig, IncomingCallInfo incomingCallInfo, Object obj, OverlayConfigManagerHolder overlayConfigManagerHolder, Long l, String str3) {
        if (str == null) {
            C1RM.A00(str);
        } else if (str2 == null) {
            C1RM.A00(str2);
        } else {
            if (callContext != null) {
                this.localCallId = str;
                this.appId = str2;
                this.callContext = callContext;
                this.outgoingCallConfig = outgoingCallConfig;
                this.incomingCallInfo = incomingCallInfo;
                this.signalingSessionHolder = obj;
                this.overlayConfigManager = overlayConfigManagerHolder;
                this.connectionId = l;
                this.connectionLoggingId = str3;
                return;
            }
            C1RM.A00(callContext);
        }
        throw C0RU.createAndThrow();
    }

    public static native CallIntent createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallIntent) {
                CallIntent callIntent = (CallIntent) obj;
                if (this.localCallId.equals(callIntent.localCallId) && this.appId.equals(callIntent.appId) && this.callContext.equals(callIntent.callContext)) {
                    OutgoingCallConfig outgoingCallConfig = this.outgoingCallConfig;
                    OutgoingCallConfig outgoingCallConfig2 = callIntent.outgoingCallConfig;
                    if (outgoingCallConfig != null ? outgoingCallConfig.equals(outgoingCallConfig2) : outgoingCallConfig2 == null) {
                        IncomingCallInfo incomingCallInfo = this.incomingCallInfo;
                        IncomingCallInfo incomingCallInfo2 = callIntent.incomingCallInfo;
                        if (incomingCallInfo == null) {
                            if (incomingCallInfo2 != null) {
                                return false;
                            }
                        } else if (incomingCallInfo.equals(incomingCallInfo2)) {
                        }
                        Object obj2 = this.signalingSessionHolder;
                        Object obj3 = callIntent.signalingSessionHolder;
                        if (obj2 == null) {
                            if (obj3 != null) {
                                return false;
                            }
                        } else if (obj2.equals(obj3)) {
                        }
                        OverlayConfigManagerHolder overlayConfigManagerHolder = this.overlayConfigManager;
                        OverlayConfigManagerHolder overlayConfigManagerHolder2 = callIntent.overlayConfigManager;
                        if (overlayConfigManagerHolder == null) {
                            if (overlayConfigManagerHolder2 != null) {
                                return false;
                            }
                        } else if (overlayConfigManagerHolder.equals(overlayConfigManagerHolder2)) {
                        }
                        Long l = this.connectionId;
                        Long l2 = callIntent.connectionId;
                        if (l == null) {
                            if (l2 != null) {
                                return false;
                            }
                        } else if (l.equals(l2)) {
                        }
                        String str = this.connectionLoggingId;
                        String str2 = callIntent.connectionLoggingId;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((AnonymousClass002.A03(this.callContext, AnonymousClass001.A04(this.appId, AnonymousClass001.A04(this.localCallId, 527))) + AnonymousClass001.A00(this.outgoingCallConfig)) * 31) + AnonymousClass001.A00(this.incomingCallInfo)) * 31) + AnonymousClass001.A00(this.signalingSessionHolder)) * 31) + AnonymousClass001.A00(this.overlayConfigManager)) * 31) + AnonymousClass001.A00(this.connectionId)) * 31) + AbstractC93734aB.A04(this.connectionLoggingId);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallIntent{localCallId=");
        sbA0k.append(this.localCallId);
        sbA0k.append(",appId=");
        sbA0k.append(this.appId);
        sbA0k.append(",callContext=");
        sbA0k.append(this.callContext);
        sbA0k.append(",outgoingCallConfig=");
        sbA0k.append(this.outgoingCallConfig);
        sbA0k.append(",incomingCallInfo=");
        sbA0k.append(this.incomingCallInfo);
        sbA0k.append(",signalingSessionHolder=");
        sbA0k.append(this.signalingSessionHolder);
        sbA0k.append(",overlayConfigManager=");
        sbA0k.append(this.overlayConfigManager);
        sbA0k.append(",connectionId=");
        sbA0k.append(this.connectionId);
        sbA0k.append(",connectionLoggingId=");
        return AbstractC165647oU.A0b(this.connectionLoggingId, sbA0k);
    }
}
