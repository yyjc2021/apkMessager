package com.facebook.rsys.devxagent.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165597oP;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class DevXAgentCallStartParams {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(12);
    public static long sMcfTypeId;
    public final String actorId;
    public final String agentCallId;
    public final VoiceAdContext callAdContext;
    public final String callTrigger;
    public final String callablePostId;
    public final boolean creatorAiCall;
    public final String doorId;
    public final String genaiTier;
    public final ArrayList initialData;
    public final boolean isVideo;
    public final String jsonContext;
    public final boolean liveAiCall;
    public final String liveBroadcastId;
    public final boolean mandateE2ee;
    public final boolean metaAiCall;
    public final String metaAiConfig;
    public final ArrayList peersToRing;
    public final String roomUrl;
    public final String threadId;
    public final boolean ugcAiCall;
    public final boolean ugcAiScenesCall;
    public final String userid;

    public DevXAgentCallStartParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, VoiceAdContext voiceAdContext, String str8, ArrayList arrayList, String str9, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, ArrayList arrayList2, String str10, String str11, String str12) {
        AbstractC165627oS.A1S(str, z);
        AbstractC165627oS.A1S(Boolean.valueOf(z2), z3);
        AbstractC165627oS.A1S(Boolean.valueOf(z4), z5);
        AbstractC165627oS.A1S(Boolean.valueOf(z6), z7);
        this.agentCallId = str;
        this.userid = str2;
        this.roomUrl = str3;
        this.doorId = str4;
        this.threadId = str5;
        this.callablePostId = str6;
        this.liveBroadcastId = str7;
        this.callAdContext = voiceAdContext;
        this.genaiTier = str8;
        this.peersToRing = arrayList;
        this.actorId = str9;
        this.isVideo = z;
        this.mandateE2ee = z2;
        this.metaAiCall = z3;
        this.liveAiCall = z4;
        this.creatorAiCall = z5;
        this.ugcAiCall = z6;
        this.ugcAiScenesCall = z7;
        this.initialData = arrayList2;
        this.jsonContext = str10;
        this.metaAiConfig = str11;
        this.callTrigger = str12;
    }

    public static native DevXAgentCallStartParams createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DevXAgentCallStartParams) {
                DevXAgentCallStartParams devXAgentCallStartParams = (DevXAgentCallStartParams) obj;
                if (this.agentCallId.equals(devXAgentCallStartParams.agentCallId)) {
                    String str = this.userid;
                    String str2 = devXAgentCallStartParams.userid;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.roomUrl;
                        String str4 = devXAgentCallStartParams.roomUrl;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.doorId;
                        String str6 = devXAgentCallStartParams.doorId;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        String str7 = this.threadId;
                        String str8 = devXAgentCallStartParams.threadId;
                        if (str7 == null) {
                            if (str8 != null) {
                                return false;
                            }
                        } else if (str7.equals(str8)) {
                        }
                        String str9 = this.callablePostId;
                        String str10 = devXAgentCallStartParams.callablePostId;
                        if (str9 == null) {
                            if (str10 != null) {
                                return false;
                            }
                        } else if (str9.equals(str10)) {
                        }
                        String str11 = this.liveBroadcastId;
                        String str12 = devXAgentCallStartParams.liveBroadcastId;
                        if (str11 == null) {
                            if (str12 != null) {
                                return false;
                            }
                        } else if (str11.equals(str12)) {
                        }
                        VoiceAdContext voiceAdContext = this.callAdContext;
                        VoiceAdContext voiceAdContext2 = devXAgentCallStartParams.callAdContext;
                        if (voiceAdContext == null) {
                            if (voiceAdContext2 != null) {
                                return false;
                            }
                        } else if (voiceAdContext.equals(voiceAdContext2)) {
                        }
                        String str13 = this.genaiTier;
                        String str14 = devXAgentCallStartParams.genaiTier;
                        if (str13 == null) {
                            if (str14 != null) {
                                return false;
                            }
                        } else if (str13.equals(str14)) {
                        }
                        ArrayList arrayList = this.peersToRing;
                        ArrayList arrayList2 = devXAgentCallStartParams.peersToRing;
                        if (arrayList == null) {
                            if (arrayList2 != null) {
                                return false;
                            }
                        } else if (arrayList.equals(arrayList2)) {
                        }
                        String str15 = this.actorId;
                        String str16 = devXAgentCallStartParams.actorId;
                        if (str15 == null) {
                            if (str16 != null) {
                                return false;
                            }
                        } else if (str15.equals(str16)) {
                        }
                        if (this.isVideo == devXAgentCallStartParams.isVideo && this.mandateE2ee == devXAgentCallStartParams.mandateE2ee && this.metaAiCall == devXAgentCallStartParams.metaAiCall && this.liveAiCall == devXAgentCallStartParams.liveAiCall && this.creatorAiCall == devXAgentCallStartParams.creatorAiCall && this.ugcAiCall == devXAgentCallStartParams.ugcAiCall && this.ugcAiScenesCall == devXAgentCallStartParams.ugcAiScenesCall) {
                            ArrayList arrayList3 = this.initialData;
                            ArrayList arrayList4 = devXAgentCallStartParams.initialData;
                            if (arrayList3 == null) {
                                if (arrayList4 != null) {
                                    return false;
                                }
                            } else if (arrayList3.equals(arrayList4)) {
                            }
                            String str17 = this.jsonContext;
                            String str18 = devXAgentCallStartParams.jsonContext;
                            if (str17 == null) {
                                if (str18 != null) {
                                    return false;
                                }
                            } else if (str17.equals(str18)) {
                            }
                            String str19 = this.metaAiConfig;
                            String str20 = devXAgentCallStartParams.metaAiConfig;
                            if (str19 == null) {
                                if (str20 != null) {
                                    return false;
                                }
                            } else if (str19.equals(str20)) {
                            }
                            String str21 = this.callTrigger;
                            String str22 = devXAgentCallStartParams.callTrigger;
                            if (str21 == null) {
                                if (str22 != null) {
                                    return false;
                                }
                            } else if (str21.equals(str22)) {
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
        return ((((((((((((((((((((((((((((((((((((((((AnonymousClass001.A04(this.agentCallId, 527) + C18P.A05(this.userid)) * 31) + C18P.A05(this.roomUrl)) * 31) + C18P.A05(this.doorId)) * 31) + C18P.A05(this.threadId)) * 31) + C18P.A05(this.callablePostId)) * 31) + C18P.A05(this.liveBroadcastId)) * 31) + AnonymousClass001.A00(this.callAdContext)) * 31) + C18P.A05(this.genaiTier)) * 31) + AnonymousClass001.A00(this.peersToRing)) * 31) + C18P.A05(this.actorId)) * 31) + (this.isVideo ? 1 : 0)) * 31) + (this.mandateE2ee ? 1 : 0)) * 31) + (this.metaAiCall ? 1 : 0)) * 31) + (this.liveAiCall ? 1 : 0)) * 31) + (this.creatorAiCall ? 1 : 0)) * 31) + (this.ugcAiCall ? 1 : 0)) * 31) + (this.ugcAiScenesCall ? 1 : 0)) * 31) + AnonymousClass001.A00(this.initialData)) * 31) + C18P.A05(this.jsonContext)) * 31) + C18P.A05(this.metaAiConfig)) * 31) + AbstractC93734aB.A04(this.callTrigger);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DevXAgentCallStartParams{agentCallId=");
        sbA0k.append(this.agentCallId);
        sbA0k.append(",userid=");
        sbA0k.append(this.userid);
        sbA0k.append(",roomUrl=");
        sbA0k.append(this.roomUrl);
        sbA0k.append(",doorId=");
        sbA0k.append(this.doorId);
        sbA0k.append(",threadId=");
        sbA0k.append(this.threadId);
        sbA0k.append(AbstractC165597oP.A00(260));
        sbA0k.append(this.callablePostId);
        sbA0k.append(AbstractC165597oP.A00(261));
        sbA0k.append(this.liveBroadcastId);
        sbA0k.append(",callAdContext=");
        sbA0k.append(this.callAdContext);
        sbA0k.append(",genaiTier=");
        sbA0k.append(this.genaiTier);
        sbA0k.append(",peersToRing=");
        sbA0k.append(this.peersToRing);
        sbA0k.append(AbstractC165597oP.A00(122));
        sbA0k.append(this.actorId);
        sbA0k.append(",isVideo=");
        sbA0k.append(this.isVideo);
        sbA0k.append(",mandateE2ee=");
        sbA0k.append(this.mandateE2ee);
        sbA0k.append(",metaAiCall=");
        sbA0k.append(this.metaAiCall);
        sbA0k.append(",liveAiCall=");
        sbA0k.append(this.liveAiCall);
        sbA0k.append(",creatorAiCall=");
        sbA0k.append(this.creatorAiCall);
        sbA0k.append(",ugcAiCall=");
        sbA0k.append(this.ugcAiCall);
        sbA0k.append(",ugcAiScenesCall=");
        sbA0k.append(this.ugcAiScenesCall);
        sbA0k.append(",initialData=");
        sbA0k.append(this.initialData);
        sbA0k.append(",jsonContext=");
        sbA0k.append(this.jsonContext);
        sbA0k.append(",metaAiConfig=");
        sbA0k.append(this.metaAiConfig);
        sbA0k.append(AbstractC165597oP.A00(123));
        return AbstractC165647oU.A0b(this.callTrigger, sbA0k);
    }
}
