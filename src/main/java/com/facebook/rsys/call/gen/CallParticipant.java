package com.facebook.rsys.call.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.callinfo.gen.UserProfile;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CallParticipant {
    public static InterfaceC881448s CONVERTER = new C187028r1(16);
    public static long sMcfTypeId;
    public final String aliasId;
    public final boolean isCaller;
    public final boolean isService;
    public final ParticipantMediaState mediaState;
    public final String representativeId;
    public final Long sctpNodeId;
    public final int state;
    public final String userId;
    public final UserProfile userProfile;
    public final String username;

    public CallParticipant(String str, String str2, String str3, String str4, UserProfile userProfile, boolean z, boolean z2, ParticipantMediaState participantMediaState, int i, Long l) {
        if (str == null) {
            C1RM.A00(str);
        } else if (userProfile != null) {
            Object objValueOf = Boolean.valueOf(z);
            if (objValueOf == null || (objValueOf = Boolean.valueOf(z2)) == null) {
                C1RM.A00(objValueOf);
            } else if (participantMediaState != null) {
                objValueOf = Integer.valueOf(i);
                if (objValueOf != null) {
                    this.userId = str;
                    this.representativeId = str2;
                    this.aliasId = str3;
                    this.username = str4;
                    this.userProfile = userProfile;
                    this.isCaller = z;
                    this.isService = z2;
                    this.mediaState = participantMediaState;
                    this.state = i;
                    this.sctpNodeId = l;
                    return;
                }
                C1RM.A00(objValueOf);
            } else {
                C1RM.A00(participantMediaState);
            }
        } else {
            C1RM.A00(userProfile);
        }
        throw C0RU.createAndThrow();
    }

    public static native CallParticipant createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallParticipant) {
                CallParticipant callParticipant = (CallParticipant) obj;
                if (this.userId.equals(callParticipant.userId)) {
                    String str = this.representativeId;
                    String str2 = callParticipant.representativeId;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.aliasId;
                        String str4 = callParticipant.aliasId;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.username;
                        String str6 = callParticipant.username;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        if (this.userProfile.equals(callParticipant.userProfile) && this.isCaller == callParticipant.isCaller && this.isService == callParticipant.isService && this.mediaState.equals(callParticipant.mediaState) && this.state == callParticipant.state) {
                            Long l = this.sctpNodeId;
                            Long l2 = callParticipant.sctpNodeId;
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
        return ((AnonymousClass002.A03(this.mediaState, (((AnonymousClass002.A03(this.userProfile, (((((AnonymousClass001.A04(this.userId, 527) + C18P.A05(this.representativeId)) * 31) + C18P.A05(this.aliasId)) * 31) + C18P.A05(this.username)) * 31) + (this.isCaller ? 1 : 0)) * 31) + (this.isService ? 1 : 0)) * 31) + this.state) * 31) + AbstractC93734aB.A02(this.sctpNodeId);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallParticipant{userId=");
        sbA0k.append(this.userId);
        sbA0k.append(",representativeId=");
        sbA0k.append(this.representativeId);
        sbA0k.append(",aliasId=");
        sbA0k.append(this.aliasId);
        sbA0k.append(",username=");
        sbA0k.append(this.username);
        sbA0k.append(",userProfile=");
        sbA0k.append(this.userProfile);
        sbA0k.append(",isCaller=");
        sbA0k.append(this.isCaller);
        sbA0k.append(",isService=");
        sbA0k.append(this.isService);
        sbA0k.append(",mediaState=");
        sbA0k.append(this.mediaState);
        sbA0k.append(",state=");
        sbA0k.append(this.state);
        sbA0k.append(",sctpNodeId=");
        return AbstractC165637oT.A0v(this.sctpNodeId, sbA0k);
    }
}
