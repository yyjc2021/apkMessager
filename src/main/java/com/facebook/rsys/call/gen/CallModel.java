package com.facebook.rsys.call.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callinfo.gen.CallInfo;
import java.util.ArrayList;
import java.util.Map;
import p000X.AbstractC165597oP;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C1RM;
import p000X.C62742si;
import p000X.InterfaceC881448s;

/* loaded from: classes2.dex */
public class CallModel {
    public static InterfaceC881448s CONVERTER = new C62742si(0);
    public static long sMcfTypeId;
    public final boolean acceptRemoteVideoEnabled;
    public final long callAnsweredTimestampMs;
    public final long callConnectedTimestampMs;
    public final CallContext callContext;
    public final long callCreatedTimestampMs;
    public final long callEndedTimestampMs;
    public final CallInfo callInfo;
    public final int callStartedWithCamera;
    public final String callTrigger;
    public final boolean canSendMultipleVideoStreams;
    public final boolean canSendScreenshareStream;
    public final String clientEndpointId;
    public final int connectionQuality;
    public final int inCallState;
    public final ArrayList initialDataMessages;
    public final int initialDirection;
    public final boolean inviteRequestedVideo;
    public final boolean joinAttemptSent;
    public final int joinMode;
    public final boolean maxParticipantsReached;
    public final ArrayList notifications;
    public final long numSuccessfulRejoins;
    public final long rejoinAttempts;
    public final long rejoinTotalAttempts;
    public final ArrayList remoteParticipants;
    public final int requiredVideoEscalationConsent;
    public final CallParticipant selfParticipant;
    public final CallParticipant serviceParticipant;
    public final String sharedCallId;
    public final boolean supportsSctp;
    public final int transferState;
    public final Map userCapabilities;

    /* JADX WARN: Removed duplicated region for block: B:136:0x014c A[PHI: r0
      0x014c: PHI (r0v1 java.lang.Object) = 
      (r0v0 java.lang.Object)
      (r0v3 java.lang.Object)
      (r0v4 java.lang.Object)
      (r0v5 java.lang.Object)
      (r0v6 java.lang.Object)
      (r0v7 java.lang.Object)
      (r0v8 java.lang.Object)
      (r0v9 java.lang.Object)
      (r0v10 java.lang.Object)
      (r0v11 java.lang.Object)
      (r0v12 java.lang.Object)
      (r0v13 java.lang.Object)
      (r0v14 java.lang.Object)
      (r0v15 java.lang.Object)
      (r0v16 java.lang.Object)
      (r0v17 java.lang.Object)
      (r0v18 java.lang.Object)
      (r0v19 java.lang.Object)
      (r0v20 java.lang.Object)
      (r0v21 java.lang.Object)
      (r0v22 java.lang.Object)
     binds: [B:73:0x000b, B:75:0x0013, B:77:0x001b, B:79:0x0023, B:81:0x002b, B:83:0x0033, B:85:0x003b, B:87:0x0043, B:89:0x004b, B:101:0x0067, B:103:0x006f, B:105:0x0077, B:109:0x0083, B:111:0x008b, B:113:0x0093, B:115:0x009b, B:117:0x00a3, B:119:0x00ab, B:121:0x00b3, B:125:0x00bf, B:127:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CallModel(int i, long j, long j2, long j3, long j4, boolean z, boolean z2, int i2, int i3, CallParticipant callParticipant, ArrayList arrayList, CallParticipant callParticipant2, CallContext callContext, CallInfo callInfo, boolean z3, boolean z4, boolean z5, String str, ArrayList arrayList2, Map map, ArrayList arrayList3, int i4, int i5, long j5, long j6, long j7, int i6, int i7, String str2, boolean z6, boolean z7, String str3) {
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null || (objValueOf = Long.valueOf(j)) == null || (objValueOf = Long.valueOf(j2)) == null || (objValueOf = Long.valueOf(j3)) == null || (objValueOf = Long.valueOf(j4)) == null || (objValueOf = Boolean.valueOf(z)) == null || (objValueOf = Boolean.valueOf(z2)) == null || (objValueOf = Integer.valueOf(i2)) == null || (objValueOf = Integer.valueOf(i3)) == null) {
            C1RM.A00(objValueOf);
        } else if (callParticipant == null) {
            C1RM.A00(callParticipant);
        } else if (arrayList == null) {
            C1RM.A00(arrayList);
        } else if (callParticipant2 == null) {
            C1RM.A00(callParticipant2);
        } else if (callContext == null) {
            C1RM.A00(callContext);
        } else if (callInfo != null) {
            objValueOf = Boolean.valueOf(z3);
            if (objValueOf != null && (objValueOf = Boolean.valueOf(z4)) != null && (objValueOf = Boolean.valueOf(z5)) != null) {
                if (arrayList2 != null) {
                    objValueOf = Integer.valueOf(i4);
                    if (objValueOf != null && (objValueOf = Integer.valueOf(i5)) != null && (objValueOf = Long.valueOf(j5)) != null && (objValueOf = Long.valueOf(j6)) != null && (objValueOf = Long.valueOf(j7)) != null && (objValueOf = Integer.valueOf(i6)) != null && (objValueOf = Integer.valueOf(i7)) != null) {
                        if (str2 != null) {
                            objValueOf = Boolean.valueOf(z6);
                            if (objValueOf != null && (objValueOf = Boolean.valueOf(z7)) != null) {
                                this.inCallState = i;
                                this.callCreatedTimestampMs = j;
                                this.callAnsweredTimestampMs = j2;
                                this.callConnectedTimestampMs = j3;
                                this.callEndedTimestampMs = j4;
                                this.inviteRequestedVideo = z;
                                this.acceptRemoteVideoEnabled = z2;
                                this.requiredVideoEscalationConsent = i2;
                                this.callStartedWithCamera = i3;
                                this.selfParticipant = callParticipant;
                                this.remoteParticipants = arrayList;
                                this.serviceParticipant = callParticipant2;
                                this.callContext = callContext;
                                this.callInfo = callInfo;
                                this.maxParticipantsReached = z3;
                                this.canSendMultipleVideoStreams = z4;
                                this.canSendScreenshareStream = z5;
                                this.sharedCallId = str;
                                this.notifications = arrayList2;
                                this.userCapabilities = map;
                                this.initialDataMessages = arrayList3;
                                this.connectionQuality = i4;
                                this.initialDirection = i5;
                                this.rejoinAttempts = j5;
                                this.rejoinTotalAttempts = j6;
                                this.numSuccessfulRejoins = j7;
                                this.transferState = i6;
                                this.joinMode = i7;
                                this.clientEndpointId = str2;
                                this.supportsSctp = z6;
                                this.joinAttemptSent = z7;
                                this.callTrigger = str3;
                                return;
                            }
                            C1RM.A00(objValueOf);
                        } else {
                            C1RM.A00(str2);
                        }
                    }
                } else {
                    C1RM.A00(arrayList2);
                }
            }
        } else {
            C1RM.A00(callInfo);
        }
        throw C0RU.createAndThrow();
    }

    public static native CallModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallModel) {
                CallModel callModel = (CallModel) obj;
                if (this.inCallState == callModel.inCallState && this.callCreatedTimestampMs == callModel.callCreatedTimestampMs && this.callAnsweredTimestampMs == callModel.callAnsweredTimestampMs && this.callConnectedTimestampMs == callModel.callConnectedTimestampMs && this.callEndedTimestampMs == callModel.callEndedTimestampMs && this.inviteRequestedVideo == callModel.inviteRequestedVideo && this.acceptRemoteVideoEnabled == callModel.acceptRemoteVideoEnabled && this.requiredVideoEscalationConsent == callModel.requiredVideoEscalationConsent && this.callStartedWithCamera == callModel.callStartedWithCamera && this.selfParticipant.equals(callModel.selfParticipant) && this.remoteParticipants.equals(callModel.remoteParticipants) && this.serviceParticipant.equals(callModel.serviceParticipant) && this.callContext.equals(callModel.callContext) && this.callInfo.equals(callModel.callInfo) && this.maxParticipantsReached == callModel.maxParticipantsReached && this.canSendMultipleVideoStreams == callModel.canSendMultipleVideoStreams && this.canSendScreenshareStream == callModel.canSendScreenshareStream) {
                    String str = this.sharedCallId;
                    String str2 = callModel.sharedCallId;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.notifications.equals(callModel.notifications)) {
                            Map map = this.userCapabilities;
                            Map map2 = callModel.userCapabilities;
                            if (map == null) {
                                if (map2 != null) {
                                    return false;
                                }
                            } else if (map.equals(map2)) {
                            }
                            ArrayList arrayList = this.initialDataMessages;
                            ArrayList arrayList2 = callModel.initialDataMessages;
                            if (arrayList == null) {
                                if (arrayList2 != null) {
                                    return false;
                                }
                            } else if (arrayList.equals(arrayList2)) {
                            }
                            if (this.connectionQuality == callModel.connectionQuality && this.initialDirection == callModel.initialDirection && this.rejoinAttempts == callModel.rejoinAttempts && this.rejoinTotalAttempts == callModel.rejoinTotalAttempts && this.numSuccessfulRejoins == callModel.numSuccessfulRejoins && this.transferState == callModel.transferState && this.joinMode == callModel.joinMode && this.clientEndpointId.equals(callModel.clientEndpointId) && this.supportsSctp == callModel.supportsSctp && this.joinAttemptSent == callModel.joinAttemptSent) {
                                String str3 = this.callTrigger;
                                String str4 = callModel.callTrigger;
                                if (str3 == null) {
                                    if (str4 != null) {
                                        return false;
                                    }
                                } else if (str3.equals(str4)) {
                                }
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
        int iA03 = AnonymousClass002.A03(this.notifications, (((((((AnonymousClass002.A03(this.callInfo, AnonymousClass002.A03(this.callContext, AnonymousClass002.A03(this.serviceParticipant, AnonymousClass002.A03(this.remoteParticipants, AnonymousClass002.A03(this.selfParticipant, (((((((AnonymousClass002.A01(this.callEndedTimestampMs, AnonymousClass002.A01(this.callConnectedTimestampMs, AnonymousClass002.A01(this.callAnsweredTimestampMs, AnonymousClass002.A01(this.callCreatedTimestampMs, (527 + this.inCallState) * 31)))) + (this.inviteRequestedVideo ? 1 : 0)) * 31) + (this.acceptRemoteVideoEnabled ? 1 : 0)) * 31) + this.requiredVideoEscalationConsent) * 31) + this.callStartedWithCamera) * 31))))) + (this.maxParticipantsReached ? 1 : 0)) * 31) + (this.canSendMultipleVideoStreams ? 1 : 0)) * 31) + (this.canSendScreenshareStream ? 1 : 0)) * 31) + C18P.A05(this.sharedCallId)) * 31);
        Map map = this.userCapabilities;
        int iA04 = (((AnonymousClass001.A04(this.clientEndpointId, (((AnonymousClass002.A01(this.numSuccessfulRejoins, AnonymousClass002.A01(this.rejoinTotalAttempts, AnonymousClass002.A01(this.rejoinAttempts, (((((((iA03 + (map == null ? 0 : map.hashCode())) * 31) + AnonymousClass001.A00(this.initialDataMessages)) * 31) + this.connectionQuality) * 31) + this.initialDirection) * 31))) + this.transferState) * 31) + this.joinMode) * 31) + (this.supportsSctp ? 1 : 0)) * 31) + (this.joinAttemptSent ? 1 : 0)) * 31;
        String str = this.callTrigger;
        return iA04 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallModel{inCallState=");
        sbA0k.append(this.inCallState);
        sbA0k.append(",callCreatedTimestampMs=");
        sbA0k.append(this.callCreatedTimestampMs);
        sbA0k.append(",callAnsweredTimestampMs=");
        sbA0k.append(this.callAnsweredTimestampMs);
        sbA0k.append(",callConnectedTimestampMs=");
        sbA0k.append(this.callConnectedTimestampMs);
        sbA0k.append(",callEndedTimestampMs=");
        sbA0k.append(this.callEndedTimestampMs);
        sbA0k.append(",inviteRequestedVideo=");
        sbA0k.append(this.inviteRequestedVideo);
        sbA0k.append(",acceptRemoteVideoEnabled=");
        sbA0k.append(this.acceptRemoteVideoEnabled);
        sbA0k.append(",requiredVideoEscalationConsent=");
        sbA0k.append(this.requiredVideoEscalationConsent);
        sbA0k.append(",callStartedWithCamera=");
        sbA0k.append(this.callStartedWithCamera);
        sbA0k.append(",selfParticipant=");
        sbA0k.append(this.selfParticipant);
        sbA0k.append(",remoteParticipants=");
        sbA0k.append(this.remoteParticipants);
        sbA0k.append(",serviceParticipant=");
        sbA0k.append(this.serviceParticipant);
        sbA0k.append(AbstractC165597oP.A00(259));
        sbA0k.append(this.callContext);
        sbA0k.append(",callInfo=");
        sbA0k.append(this.callInfo);
        sbA0k.append(",maxParticipantsReached=");
        sbA0k.append(this.maxParticipantsReached);
        sbA0k.append(",canSendMultipleVideoStreams=");
        sbA0k.append(this.canSendMultipleVideoStreams);
        sbA0k.append(",canSendScreenshareStream=");
        sbA0k.append(this.canSendScreenshareStream);
        sbA0k.append(",sharedCallId=");
        sbA0k.append(this.sharedCallId);
        sbA0k.append(",notifications=");
        sbA0k.append(this.notifications);
        sbA0k.append(",userCapabilities=");
        sbA0k.append(this.userCapabilities);
        sbA0k.append(",initialDataMessages=");
        sbA0k.append(this.initialDataMessages);
        sbA0k.append(",connectionQuality=");
        sbA0k.append(this.connectionQuality);
        sbA0k.append(",initialDirection=");
        sbA0k.append(this.initialDirection);
        sbA0k.append(",rejoinAttempts=");
        sbA0k.append(this.rejoinAttempts);
        sbA0k.append(",rejoinTotalAttempts=");
        sbA0k.append(this.rejoinTotalAttempts);
        sbA0k.append(",numSuccessfulRejoins=");
        sbA0k.append(this.numSuccessfulRejoins);
        sbA0k.append(",transferState=");
        sbA0k.append(this.transferState);
        sbA0k.append(",joinMode=");
        sbA0k.append(this.joinMode);
        sbA0k.append(",clientEndpointId=");
        sbA0k.append(this.clientEndpointId);
        sbA0k.append(",supportsSctp=");
        sbA0k.append(this.supportsSctp);
        sbA0k.append(",joinAttemptSent=");
        sbA0k.append(this.joinAttemptSent);
        sbA0k.append(AbstractC165597oP.A00(123));
        sbA0k.append(this.callTrigger);
        return C18O.A0n(sbA0k);
    }
}
