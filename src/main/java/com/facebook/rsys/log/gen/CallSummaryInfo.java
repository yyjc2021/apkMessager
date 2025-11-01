package com.facebook.rsys.log.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18M;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CallSummaryInfo {
    public static InterfaceC881448s CONVERTER = new C187028r1(51);
    public static long sMcfTypeId;
    public final Long autoRejoinCount;
    public final Long autoRejoinSuccessfulCount;
    public final Long batteryEndLevel;
    public final Long batteryStartLevel;
    public final long callAnsweredTime;
    public final long callConnectedTime;
    public final long callCreatedTime;
    public final long callEndedTime;
    public final String callTrigger;
    public final String clientSessionId;
    public final String coldStartReason;
    public final Long deviceShutdownTime;
    public final String endCallAppState;
    public final String endCallReason;
    public final String endCallSubreason;
    public final Long engineCreatedTime;
    public final Boolean inviteRequestedVideo;
    public final Boolean isAutomation;
    public final boolean isCaller;
    public final Boolean isConnectedEnd;
    public final String joinMode;
    public final Long joinableCompleteTime;
    public final String joiningContext;
    public final long lastUpdatedTime;
    public final String localCallId;
    public final Long localVideoDuration;
    public final Long maxConcurrentConnectedParticipant;
    public final Long mediaGateBlockedFrameCount;
    public final String peerId;
    public final Boolean remoteEnded;
    public final Long remoteVideoDuration;
    public final Long rtcActorId;
    public final String sharedCallId;
    public final Long signalingProtocol;
    public final long steadyTime;
    public final long systemTime;
    public final String videoEscalationStatus;
    public final Boolean wasDeviceCharged;
    public final Boolean wearableAudioEnabled;
    public final Boolean wearableVideoEnabled;
    public final String webDeviceId;
    public final String webrtcVersion;

    public class Builder {
        public Long autoRejoinCount;
        public Long autoRejoinSuccessfulCount;
        public Long batteryEndLevel;
        public Long batteryStartLevel;
        public long callAnsweredTime;
        public long callConnectedTime;
        public long callCreatedTime;
        public long callEndedTime;
        public String callTrigger;
        public String clientSessionId;
        public String coldStartReason;
        public Long deviceShutdownTime;
        public String endCallAppState;
        public String endCallReason;
        public String endCallSubreason;
        public Long engineCreatedTime;
        public Boolean inviteRequestedVideo;
        public Boolean isAutomation;
        public boolean isCaller;
        public Boolean isConnectedEnd;
        public String joinMode;
        public Long joinableCompleteTime;
        public String joiningContext;
        public long lastUpdatedTime;
        public String localCallId;
        public Long localVideoDuration;
        public Long maxConcurrentConnectedParticipant;
        public Long mediaGateBlockedFrameCount;
        public String peerId;
        public Boolean remoteEnded;
        public Long remoteVideoDuration;
        public Long rtcActorId;
        public String sharedCallId;
        public Long signalingProtocol;
        public long steadyTime;
        public long systemTime;
        public String videoEscalationStatus;
        public Boolean wasDeviceCharged;
        public Boolean wearableAudioEnabled;
        public Boolean wearableVideoEnabled;
        public String webDeviceId;
        public String webrtcVersion;

        public CallSummaryInfo build() {
            return new CallSummaryInfo(this);
        }
    }

    public CallSummaryInfo(Builder builder) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        String str = builder.localCallId;
        if (str != null) {
            long j6 = builder.systemTime;
            Long lValueOf = Long.valueOf(j6);
            if (lValueOf == null || (lValueOf = Long.valueOf((j = builder.steadyTime))) == null || (lValueOf = Long.valueOf((j2 = builder.callCreatedTime))) == null || (lValueOf = Long.valueOf((j3 = builder.callAnsweredTime))) == null || (lValueOf = Long.valueOf((j4 = builder.callConnectedTime))) == null || (lValueOf = Long.valueOf((j5 = builder.callEndedTime))) == null) {
                C1RM.A00(lValueOf);
            } else {
                long j7 = builder.lastUpdatedTime;
                Object objValueOf = Long.valueOf(j7);
                if (objValueOf == null) {
                    C1RM.A00(objValueOf);
                } else {
                    String str2 = builder.callTrigger;
                    if (str2 != null) {
                        boolean z = builder.isCaller;
                        objValueOf = Boolean.valueOf(z);
                        if (objValueOf != null) {
                            this.localCallId = str;
                            this.sharedCallId = builder.sharedCallId;
                            this.systemTime = j6;
                            this.steadyTime = j;
                            this.callCreatedTime = j2;
                            this.engineCreatedTime = builder.engineCreatedTime;
                            this.callAnsweredTime = j3;
                            this.callConnectedTime = j4;
                            this.callEndedTime = j5;
                            this.joinableCompleteTime = builder.joinableCompleteTime;
                            this.lastUpdatedTime = j7;
                            this.callTrigger = str2;
                            this.isCaller = z;
                            this.peerId = builder.peerId;
                            this.endCallReason = builder.endCallReason;
                            this.remoteEnded = builder.remoteEnded;
                            this.inviteRequestedVideo = builder.inviteRequestedVideo;
                            this.mediaGateBlockedFrameCount = builder.mediaGateBlockedFrameCount;
                            this.videoEscalationStatus = builder.videoEscalationStatus;
                            this.localVideoDuration = builder.localVideoDuration;
                            this.remoteVideoDuration = builder.remoteVideoDuration;
                            this.batteryStartLevel = builder.batteryStartLevel;
                            this.batteryEndLevel = builder.batteryEndLevel;
                            this.wasDeviceCharged = builder.wasDeviceCharged;
                            this.joiningContext = builder.joiningContext;
                            this.webDeviceId = builder.webDeviceId;
                            this.endCallSubreason = builder.endCallSubreason;
                            this.coldStartReason = builder.coldStartReason;
                            this.isConnectedEnd = builder.isConnectedEnd;
                            this.deviceShutdownTime = builder.deviceShutdownTime;
                            this.maxConcurrentConnectedParticipant = builder.maxConcurrentConnectedParticipant;
                            this.rtcActorId = builder.rtcActorId;
                            this.autoRejoinCount = builder.autoRejoinCount;
                            this.joinMode = builder.joinMode;
                            this.autoRejoinSuccessfulCount = builder.autoRejoinSuccessfulCount;
                            this.webrtcVersion = builder.webrtcVersion;
                            this.clientSessionId = builder.clientSessionId;
                            this.endCallAppState = builder.endCallAppState;
                            this.isAutomation = builder.isAutomation;
                            this.signalingProtocol = builder.signalingProtocol;
                            this.wearableAudioEnabled = builder.wearableAudioEnabled;
                            this.wearableVideoEnabled = builder.wearableVideoEnabled;
                            return;
                        }
                        C1RM.A00(objValueOf);
                    } else {
                        C1RM.A00(str2);
                    }
                }
            }
        } else {
            C1RM.A00(str);
        }
        throw C0RU.createAndThrow();
    }

    public static native CallSummaryInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    /* JADX WARN: Code restructure failed: missing block: B:213:0x022d, code lost:
    
        if (r1.equals(r0) != false) goto L214;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallSummaryInfo) {
                CallSummaryInfo callSummaryInfo = (CallSummaryInfo) obj;
                if (this.localCallId.equals(callSummaryInfo.localCallId)) {
                    String str = this.sharedCallId;
                    String str2 = callSummaryInfo.sharedCallId;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.systemTime == callSummaryInfo.systemTime && this.steadyTime == callSummaryInfo.steadyTime && this.callCreatedTime == callSummaryInfo.callCreatedTime) {
                            Long l = this.engineCreatedTime;
                            Long l2 = callSummaryInfo.engineCreatedTime;
                            if (l == null) {
                                if (l2 != null) {
                                    return false;
                                }
                            } else if (l.equals(l2)) {
                            }
                            if (this.callAnsweredTime == callSummaryInfo.callAnsweredTime && this.callConnectedTime == callSummaryInfo.callConnectedTime && this.callEndedTime == callSummaryInfo.callEndedTime) {
                                Long l3 = this.joinableCompleteTime;
                                Long l4 = callSummaryInfo.joinableCompleteTime;
                                if (l3 == null) {
                                    if (l4 != null) {
                                        return false;
                                    }
                                } else if (l3.equals(l4)) {
                                }
                                if (this.lastUpdatedTime == callSummaryInfo.lastUpdatedTime && this.callTrigger.equals(callSummaryInfo.callTrigger) && this.isCaller == callSummaryInfo.isCaller) {
                                    String str3 = this.peerId;
                                    String str4 = callSummaryInfo.peerId;
                                    if (str3 == null) {
                                        if (str4 != null) {
                                            return false;
                                        }
                                    } else if (str3.equals(str4)) {
                                    }
                                    String str5 = this.endCallReason;
                                    String str6 = callSummaryInfo.endCallReason;
                                    if (str5 == null) {
                                        if (str6 != null) {
                                            return false;
                                        }
                                    } else if (str5.equals(str6)) {
                                    }
                                    Boolean bool = this.remoteEnded;
                                    Boolean bool2 = callSummaryInfo.remoteEnded;
                                    if (bool == null) {
                                        if (bool2 != null) {
                                            return false;
                                        }
                                    } else if (bool.equals(bool2)) {
                                    }
                                    Boolean bool3 = this.inviteRequestedVideo;
                                    Boolean bool4 = callSummaryInfo.inviteRequestedVideo;
                                    if (bool3 == null) {
                                        if (bool4 != null) {
                                            return false;
                                        }
                                    } else if (bool3.equals(bool4)) {
                                    }
                                    Long l5 = this.mediaGateBlockedFrameCount;
                                    Long l6 = callSummaryInfo.mediaGateBlockedFrameCount;
                                    if (l5 == null) {
                                        if (l6 != null) {
                                            return false;
                                        }
                                    } else if (l5.equals(l6)) {
                                    }
                                    String str7 = this.videoEscalationStatus;
                                    String str8 = callSummaryInfo.videoEscalationStatus;
                                    if (str7 == null) {
                                        if (str8 != null) {
                                            return false;
                                        }
                                    } else if (str7.equals(str8)) {
                                    }
                                    Long l7 = this.localVideoDuration;
                                    Long l8 = callSummaryInfo.localVideoDuration;
                                    if (l7 == null) {
                                        if (l8 != null) {
                                            return false;
                                        }
                                    } else if (l7.equals(l8)) {
                                    }
                                    Long l9 = this.remoteVideoDuration;
                                    Long l10 = callSummaryInfo.remoteVideoDuration;
                                    if (l9 == null) {
                                        if (l10 != null) {
                                            return false;
                                        }
                                    } else if (l9.equals(l10)) {
                                    }
                                    Long l11 = this.batteryStartLevel;
                                    Long l12 = callSummaryInfo.batteryStartLevel;
                                    if (l11 == null) {
                                        if (l12 != null) {
                                            return false;
                                        }
                                    } else if (l11.equals(l12)) {
                                    }
                                    Long l13 = this.batteryEndLevel;
                                    Long l14 = callSummaryInfo.batteryEndLevel;
                                    if (l13 == null) {
                                        if (l14 != null) {
                                            return false;
                                        }
                                    } else if (l13.equals(l14)) {
                                    }
                                    Boolean bool5 = this.wasDeviceCharged;
                                    Boolean bool6 = callSummaryInfo.wasDeviceCharged;
                                    if (bool5 == null) {
                                        if (bool6 != null) {
                                            return false;
                                        }
                                    } else if (bool5.equals(bool6)) {
                                    }
                                    String str9 = this.joiningContext;
                                    String str10 = callSummaryInfo.joiningContext;
                                    if (str9 == null) {
                                        if (str10 != null) {
                                            return false;
                                        }
                                    } else if (str9.equals(str10)) {
                                    }
                                    String str11 = this.webDeviceId;
                                    String str12 = callSummaryInfo.webDeviceId;
                                    if (str11 == null) {
                                        if (str12 != null) {
                                            return false;
                                        }
                                    } else if (str11.equals(str12)) {
                                    }
                                    String str13 = this.endCallSubreason;
                                    String str14 = callSummaryInfo.endCallSubreason;
                                    if (str13 == null) {
                                        if (str14 != null) {
                                            return false;
                                        }
                                    } else if (str13.equals(str14)) {
                                    }
                                    String str15 = this.coldStartReason;
                                    String str16 = callSummaryInfo.coldStartReason;
                                    if (str15 == null) {
                                        if (str16 != null) {
                                            return false;
                                        }
                                    } else if (str15.equals(str16)) {
                                    }
                                    Boolean bool7 = this.isConnectedEnd;
                                    Boolean bool8 = callSummaryInfo.isConnectedEnd;
                                    if (bool7 == null) {
                                        if (bool8 != null) {
                                            return false;
                                        }
                                    } else if (bool7.equals(bool8)) {
                                    }
                                    Long l15 = this.deviceShutdownTime;
                                    Long l16 = callSummaryInfo.deviceShutdownTime;
                                    if (l15 == null) {
                                        if (l16 != null) {
                                            return false;
                                        }
                                    } else if (l15.equals(l16)) {
                                    }
                                    Long l17 = this.maxConcurrentConnectedParticipant;
                                    Long l18 = callSummaryInfo.maxConcurrentConnectedParticipant;
                                    if (l17 == null) {
                                        if (l18 != null) {
                                            return false;
                                        }
                                    } else if (l17.equals(l18)) {
                                    }
                                    Long l19 = this.rtcActorId;
                                    Long l20 = callSummaryInfo.rtcActorId;
                                    if (l19 == null) {
                                        if (l20 != null) {
                                            return false;
                                        }
                                    } else if (!l19.equals(l20)) {
                                        return false;
                                    }
                                    Long l21 = this.autoRejoinCount;
                                    Long l22 = callSummaryInfo.autoRejoinCount;
                                    if (l21 == null) {
                                        if (l22 != null) {
                                            return false;
                                        }
                                    } else if (l21.equals(l22)) {
                                    }
                                    String str17 = this.joinMode;
                                    String str18 = callSummaryInfo.joinMode;
                                    if (str17 == null) {
                                        if (str18 != null) {
                                            return false;
                                        }
                                    } else if (str17.equals(str18)) {
                                    }
                                    Long l23 = this.autoRejoinSuccessfulCount;
                                    Long l24 = callSummaryInfo.autoRejoinSuccessfulCount;
                                    if (l23 == null) {
                                        if (l24 != null) {
                                            return false;
                                        }
                                    } else if (l23.equals(l24)) {
                                    }
                                    String str19 = this.webrtcVersion;
                                    String str20 = callSummaryInfo.webrtcVersion;
                                    if (str19 == null) {
                                        if (str20 != null) {
                                            return false;
                                        }
                                    } else if (str19.equals(str20)) {
                                    }
                                    String str21 = this.clientSessionId;
                                    String str22 = callSummaryInfo.clientSessionId;
                                    if (str21 == null) {
                                        if (str22 != null) {
                                            return false;
                                        }
                                    } else if (str21.equals(str22)) {
                                    }
                                    String str23 = this.endCallAppState;
                                    String str24 = callSummaryInfo.endCallAppState;
                                    if (str23 == null) {
                                        if (str24 != null) {
                                            return false;
                                        }
                                    } else if (str23.equals(str24)) {
                                    }
                                    Boolean bool9 = this.isAutomation;
                                    Boolean bool10 = callSummaryInfo.isAutomation;
                                    if (bool9 == null) {
                                        if (bool10 != null) {
                                            return false;
                                        }
                                    } else if (bool9.equals(bool10)) {
                                    }
                                    Long l25 = this.signalingProtocol;
                                    Long l26 = callSummaryInfo.signalingProtocol;
                                    if (l25 == null) {
                                        if (l26 != null) {
                                            return false;
                                        }
                                    } else if (!l25.equals(l26)) {
                                        return false;
                                    }
                                    Boolean bool11 = this.wearableAudioEnabled;
                                    Boolean bool12 = callSummaryInfo.wearableAudioEnabled;
                                    if (bool11 == null) {
                                        if (bool12 != null) {
                                            return false;
                                        }
                                    }
                                    Boolean bool13 = this.wearableVideoEnabled;
                                    Boolean bool14 = callSummaryInfo.wearableVideoEnabled;
                                    if (bool13 == null) {
                                        if (bool14 != null) {
                                            return false;
                                        }
                                    } else if (!bool13.equals(bool14)) {
                                        return false;
                                    }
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
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((AnonymousClass001.A04(this.callTrigger, AnonymousClass002.A01(this.lastUpdatedTime, (AnonymousClass002.A01(this.callEndedTime, AnonymousClass002.A01(this.callConnectedTime, AnonymousClass002.A01(this.callAnsweredTime, (AnonymousClass002.A01(this.callCreatedTime, AnonymousClass002.A01(this.steadyTime, AnonymousClass002.A01(this.systemTime, (AnonymousClass001.A04(this.localCallId, 527) + C18P.A05(this.sharedCallId)) * 31))) + AnonymousClass001.A00(this.engineCreatedTime)) * 31))) + AnonymousClass001.A00(this.joinableCompleteTime)) * 31)) + (this.isCaller ? 1 : 0)) * 31) + C18P.A05(this.peerId)) * 31) + C18P.A05(this.endCallReason)) * 31) + AnonymousClass001.A00(this.remoteEnded)) * 31) + AnonymousClass001.A00(this.inviteRequestedVideo)) * 31) + AnonymousClass001.A00(this.mediaGateBlockedFrameCount)) * 31) + C18P.A05(this.videoEscalationStatus)) * 31) + AnonymousClass001.A00(this.localVideoDuration)) * 31) + AnonymousClass001.A00(this.remoteVideoDuration)) * 31) + AnonymousClass001.A00(this.batteryStartLevel)) * 31) + AnonymousClass001.A00(this.batteryEndLevel)) * 31) + AnonymousClass001.A00(this.wasDeviceCharged)) * 31) + C18P.A05(this.joiningContext)) * 31) + C18P.A05(this.webDeviceId)) * 31) + C18P.A05(this.endCallSubreason)) * 31) + C18P.A05(this.coldStartReason)) * 31) + AnonymousClass001.A00(this.isConnectedEnd)) * 31) + AnonymousClass001.A00(this.deviceShutdownTime)) * 31) + AnonymousClass001.A00(this.maxConcurrentConnectedParticipant)) * 31) + AnonymousClass001.A00(this.rtcActorId)) * 31) + AnonymousClass001.A00(this.autoRejoinCount)) * 31) + C18P.A05(this.joinMode)) * 31) + AnonymousClass001.A00(this.autoRejoinSuccessfulCount)) * 31) + C18P.A05(this.webrtcVersion)) * 31) + C18P.A05(this.clientSessionId)) * 31) + C18P.A05(this.endCallAppState)) * 31) + AnonymousClass001.A00(this.isAutomation)) * 31) + AnonymousClass001.A00(this.signalingProtocol)) * 31) + AnonymousClass001.A00(this.wearableAudioEnabled)) * 31) + AbstractC93734aB.A02(this.wearableVideoEnabled);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallSummaryInfo{");
        AbstractC93764aE.A17("localCallId=", this.localCallId, sbA0k);
        AbstractC93764aE.A17(C18M.A00(121), this.sharedCallId, sbA0k);
        AbstractC93764aE.A19(",systemTime=", sbA0k, this.systemTime);
        AbstractC93764aE.A19(",steadyTime=", sbA0k, this.steadyTime);
        AbstractC93764aE.A19(",callCreatedTime=", sbA0k, this.callCreatedTime);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(",engineCreatedTime=");
        sbA0k2.append(this.engineCreatedTime);
        AnonymousClass001.A1H(sbA0k, sbA0k2);
        AbstractC93764aE.A19(",callAnsweredTime=", sbA0k, this.callAnsweredTime);
        AbstractC93764aE.A19(",callConnectedTime=", sbA0k, this.callConnectedTime);
        AbstractC93764aE.A19(",callEndedTime=", sbA0k, this.callEndedTime);
        StringBuilder sbA0k3 = AnonymousClass001.A0k();
        sbA0k3.append(",joinableCompleteTime=");
        sbA0k3.append(this.joinableCompleteTime);
        AnonymousClass001.A1H(sbA0k, sbA0k3);
        AbstractC93764aE.A19(",lastUpdatedTime=", sbA0k, this.lastUpdatedTime);
        AbstractC93764aE.A17(",callTrigger=", this.callTrigger, sbA0k);
        sbA0k.append(AbstractC10760Rg.A1D(",isCaller=", this.isCaller));
        AbstractC93764aE.A17(",peerId=", this.peerId, sbA0k);
        AbstractC93764aE.A17(",endCallReason=", this.endCallReason, sbA0k);
        StringBuilder sbA0k4 = AnonymousClass001.A0k();
        sbA0k4.append(",remoteEnded=");
        StringBuilder sbA0d = AbstractC165647oU.A0d(this.remoteEnded, sbA0k4, sbA0k);
        sbA0d.append(C18M.A00(656));
        StringBuilder sbA0d2 = AbstractC165647oU.A0d(this.inviteRequestedVideo, sbA0d, sbA0k);
        sbA0d2.append(",mediaGateBlockedFrameCount=");
        sbA0d2.append(this.mediaGateBlockedFrameCount);
        AnonymousClass001.A1H(sbA0k, sbA0d2);
        AbstractC93764aE.A17(",videoEscalationStatus=", this.videoEscalationStatus, sbA0k);
        StringBuilder sbA0k5 = AnonymousClass001.A0k();
        sbA0k5.append(",localVideoDuration=");
        StringBuilder sbA0d3 = AbstractC165647oU.A0d(this.localVideoDuration, sbA0k5, sbA0k);
        sbA0d3.append(",remoteVideoDuration=");
        StringBuilder sbA0d4 = AbstractC165647oU.A0d(this.remoteVideoDuration, sbA0d3, sbA0k);
        sbA0d4.append(",batteryStartLevel=");
        StringBuilder sbA0d5 = AbstractC165647oU.A0d(this.batteryStartLevel, sbA0d4, sbA0k);
        sbA0d5.append(",batteryEndLevel=");
        StringBuilder sbA0d6 = AbstractC165647oU.A0d(this.batteryEndLevel, sbA0d5, sbA0k);
        sbA0d6.append(",wasDeviceCharged=");
        sbA0d6.append(this.wasDeviceCharged);
        AnonymousClass001.A1H(sbA0k, sbA0d6);
        AbstractC93764aE.A17(",joiningContext=", this.joiningContext, sbA0k);
        AbstractC93764aE.A17(",webDeviceId=", this.webDeviceId, sbA0k);
        AbstractC93764aE.A17(",endCallSubreason=", this.endCallSubreason, sbA0k);
        AbstractC93764aE.A17(",coldStartReason=", this.coldStartReason, sbA0k);
        StringBuilder sbA0k6 = AnonymousClass001.A0k();
        sbA0k6.append(",isConnectedEnd=");
        StringBuilder sbA0d7 = AbstractC165647oU.A0d(this.isConnectedEnd, sbA0k6, sbA0k);
        sbA0d7.append(",deviceShutdownTime=");
        StringBuilder sbA0d8 = AbstractC165647oU.A0d(this.deviceShutdownTime, sbA0d7, sbA0k);
        sbA0d8.append(",maxConcurrentConnectedParticipant=");
        StringBuilder sbA0d9 = AbstractC165647oU.A0d(this.maxConcurrentConnectedParticipant, sbA0d8, sbA0k);
        sbA0d9.append(",rtcActorId=");
        StringBuilder sbA0d10 = AbstractC165647oU.A0d(this.rtcActorId, sbA0d9, sbA0k);
        sbA0d10.append(",autoRejoinCount=");
        sbA0d10.append(this.autoRejoinCount);
        AnonymousClass001.A1H(sbA0k, sbA0d10);
        AbstractC93764aE.A17(",joinMode=", this.joinMode, sbA0k);
        StringBuilder sbA0k7 = AnonymousClass001.A0k();
        sbA0k7.append(",autoRejoinSuccessfulCount=");
        sbA0k7.append(this.autoRejoinSuccessfulCount);
        AnonymousClass001.A1H(sbA0k, sbA0k7);
        AbstractC93764aE.A17(",webrtcVersion=", this.webrtcVersion, sbA0k);
        AbstractC93764aE.A17(",clientSessionId=", this.clientSessionId, sbA0k);
        AbstractC93764aE.A17(",endCallAppState=", this.endCallAppState, sbA0k);
        StringBuilder sbA0k8 = AnonymousClass001.A0k();
        sbA0k8.append(",isAutomation=");
        StringBuilder sbA0d11 = AbstractC165647oU.A0d(this.isAutomation, sbA0k8, sbA0k);
        sbA0d11.append(",signalingProtocol=");
        StringBuilder sbA0d12 = AbstractC165647oU.A0d(this.signalingProtocol, sbA0d11, sbA0k);
        sbA0d12.append(",wearableAudioEnabled=");
        StringBuilder sbA0d13 = AbstractC165647oU.A0d(this.wearableAudioEnabled, sbA0d12, sbA0k);
        sbA0d13.append(",wearableVideoEnabled=");
        return AbstractC165647oU.A0b(AnonymousClass001.A0b(this.wearableVideoEnabled, sbA0d13), sbA0k);
    }
}
