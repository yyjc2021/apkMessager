package com.facebook.rsys.roomtypecalling.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.HashSet;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CallingAppContext {
    public static InterfaceC881448s CONVERTER = new C187028r1(74);
    public static long sMcfTypeId;
    public final String callKey;
    public final String callablePostId;
    public final HashSet callingTags;
    public final String horizonVoipZoneId;
    public final String horizonWorldId;
    public final String immersiveModeDoorId;
    public final boolean isMetaAiCall;
    public final String linkUrl;
    public final String liveBroadcastId;
    public final String phoneNumber;
    public final String pstnUserId;
    public final String rtcDoorId;
    public final String serverInfoData;
    public final String threadID;
    public final int threadType;

    public CallingAppContext(String str, int i, HashSet hashSet, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, String str10, String str11, String str12) {
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null || (objValueOf = Boolean.valueOf(z)) == null) {
            C1RM.A00(objValueOf);
            throw C0RU.createAndThrow();
        }
        this.threadID = str;
        this.threadType = i;
        this.callingTags = hashSet;
        this.serverInfoData = str2;
        this.linkUrl = str3;
        this.liveBroadcastId = str4;
        this.callablePostId = str5;
        this.immersiveModeDoorId = str6;
        this.rtcDoorId = str7;
        this.phoneNumber = str8;
        this.isMetaAiCall = z;
        this.pstnUserId = str9;
        this.horizonWorldId = str10;
        this.horizonVoipZoneId = str11;
        this.callKey = str12;
    }

    public static native CallingAppContext createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallingAppContext) {
                CallingAppContext callingAppContext = (CallingAppContext) obj;
                String str = this.threadID;
                String str2 = callingAppContext.threadID;
                if (str != null ? str.equals(str2) : str2 == null) {
                    if (this.threadType == callingAppContext.threadType) {
                        HashSet hashSet = this.callingTags;
                        HashSet hashSet2 = callingAppContext.callingTags;
                        if (hashSet == null) {
                            if (hashSet2 != null) {
                                return false;
                            }
                        } else if (hashSet.equals(hashSet2)) {
                        }
                        String str3 = this.serverInfoData;
                        String str4 = callingAppContext.serverInfoData;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.linkUrl;
                        String str6 = callingAppContext.linkUrl;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        String str7 = this.liveBroadcastId;
                        String str8 = callingAppContext.liveBroadcastId;
                        if (str7 == null) {
                            if (str8 != null) {
                                return false;
                            }
                        } else if (str7.equals(str8)) {
                        }
                        String str9 = this.callablePostId;
                        String str10 = callingAppContext.callablePostId;
                        if (str9 == null) {
                            if (str10 != null) {
                                return false;
                            }
                        } else if (str9.equals(str10)) {
                        }
                        String str11 = this.immersiveModeDoorId;
                        String str12 = callingAppContext.immersiveModeDoorId;
                        if (str11 == null) {
                            if (str12 != null) {
                                return false;
                            }
                        } else if (str11.equals(str12)) {
                        }
                        String str13 = this.rtcDoorId;
                        String str14 = callingAppContext.rtcDoorId;
                        if (str13 == null) {
                            if (str14 != null) {
                                return false;
                            }
                        } else if (str13.equals(str14)) {
                        }
                        String str15 = this.phoneNumber;
                        String str16 = callingAppContext.phoneNumber;
                        if (str15 == null) {
                            if (str16 != null) {
                                return false;
                            }
                        } else if (str15.equals(str16)) {
                        }
                        if (this.isMetaAiCall == callingAppContext.isMetaAiCall) {
                            String str17 = this.pstnUserId;
                            String str18 = callingAppContext.pstnUserId;
                            if (str17 == null) {
                                if (str18 != null) {
                                    return false;
                                }
                            } else if (str17.equals(str18)) {
                            }
                            String str19 = this.horizonWorldId;
                            String str20 = callingAppContext.horizonWorldId;
                            if (str19 == null) {
                                if (str20 != null) {
                                    return false;
                                }
                            } else if (str19.equals(str20)) {
                            }
                            String str21 = this.horizonVoipZoneId;
                            String str22 = callingAppContext.horizonVoipZoneId;
                            if (str21 == null) {
                                if (str22 != null) {
                                    return false;
                                }
                            } else if (str21.equals(str22)) {
                            }
                            String str23 = this.callKey;
                            String str24 = callingAppContext.callKey;
                            if (str23 == null) {
                                if (str24 != null) {
                                    return false;
                                }
                            } else if (str23.equals(str24)) {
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
        return ((((((((((((((((((((((((((((527 + C18P.A05(this.threadID)) * 31) + this.threadType) * 31) + AnonymousClass001.A00(this.callingTags)) * 31) + C18P.A05(this.serverInfoData)) * 31) + C18P.A05(this.linkUrl)) * 31) + C18P.A05(this.liveBroadcastId)) * 31) + C18P.A05(this.callablePostId)) * 31) + C18P.A05(this.immersiveModeDoorId)) * 31) + C18P.A05(this.rtcDoorId)) * 31) + C18P.A05(this.phoneNumber)) * 31) + (this.isMetaAiCall ? 1 : 0)) * 31) + C18P.A05(this.pstnUserId)) * 31) + C18P.A05(this.horizonWorldId)) * 31) + C18P.A05(this.horizonVoipZoneId)) * 31) + AbstractC93734aB.A04(this.callKey);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallingAppContext{threadID=");
        sbA0k.append(this.threadID);
        sbA0k.append(",threadType=");
        sbA0k.append(this.threadType);
        sbA0k.append(",callingTags=");
        sbA0k.append(this.callingTags);
        sbA0k.append(",serverInfoData=");
        sbA0k.append(this.serverInfoData);
        sbA0k.append(",linkUrl=");
        sbA0k.append(this.linkUrl);
        sbA0k.append(",liveBroadcastId=");
        sbA0k.append(this.liveBroadcastId);
        sbA0k.append(",callablePostId=");
        sbA0k.append(this.callablePostId);
        sbA0k.append(",immersiveModeDoorId=");
        sbA0k.append(this.immersiveModeDoorId);
        sbA0k.append(",rtcDoorId=");
        sbA0k.append(this.rtcDoorId);
        sbA0k.append(",phoneNumber=");
        sbA0k.append(this.phoneNumber);
        sbA0k.append(",isMetaAiCall=");
        sbA0k.append(this.isMetaAiCall);
        sbA0k.append(",pstnUserId=");
        sbA0k.append(this.pstnUserId);
        sbA0k.append(",horizonWorldId=");
        sbA0k.append(this.horizonWorldId);
        sbA0k.append(",horizonVoipZoneId=");
        sbA0k.append(this.horizonVoipZoneId);
        sbA0k.append(",callKey=");
        return AbstractC165647oU.A0b(this.callKey, sbA0k);
    }
}
