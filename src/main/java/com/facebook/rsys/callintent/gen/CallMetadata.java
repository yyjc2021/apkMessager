package com.facebook.rsys.callintent.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C187158rI;
import p000X.C18P;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CallMetadata {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(15);
    public static long sMcfTypeId;
    public final String aliasId;
    public final String backingIdentifier;
    public final String callerAvatarImageUri;
    public final String callerName;
    public final String callerProfile;
    public final String callerThirdPartyId;
    public final String groupThreadFbid;
    public final boolean isVideo;

    public CallMetadata(String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7) {
        AbstractC165627oS.A1S(str, z);
        this.callerName = str;
        this.callerProfile = str2;
        this.isVideo = z;
        this.backingIdentifier = str3;
        this.callerThirdPartyId = str4;
        this.groupThreadFbid = str5;
        this.callerAvatarImageUri = str6;
        this.aliasId = str7;
    }

    public static native CallMetadata createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallMetadata) {
                CallMetadata callMetadata = (CallMetadata) obj;
                if (this.callerName.equals(callMetadata.callerName)) {
                    String str = this.callerProfile;
                    String str2 = callMetadata.callerProfile;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.isVideo == callMetadata.isVideo) {
                            String str3 = this.backingIdentifier;
                            String str4 = callMetadata.backingIdentifier;
                            if (str3 == null) {
                                if (str4 != null) {
                                    return false;
                                }
                            } else if (str3.equals(str4)) {
                            }
                            String str5 = this.callerThirdPartyId;
                            String str6 = callMetadata.callerThirdPartyId;
                            if (str5 == null) {
                                if (str6 != null) {
                                    return false;
                                }
                            } else if (str5.equals(str6)) {
                            }
                            String str7 = this.groupThreadFbid;
                            String str8 = callMetadata.groupThreadFbid;
                            if (str7 == null) {
                                if (str8 != null) {
                                    return false;
                                }
                            } else if (str7.equals(str8)) {
                            }
                            String str9 = this.callerAvatarImageUri;
                            String str10 = callMetadata.callerAvatarImageUri;
                            if (str9 == null) {
                                if (str10 != null) {
                                    return false;
                                }
                            } else if (str9.equals(str10)) {
                            }
                            String str11 = this.aliasId;
                            String str12 = callMetadata.aliasId;
                            if (str11 == null) {
                                if (str12 != null) {
                                    return false;
                                }
                            } else if (str11.equals(str12)) {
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
        return ((((((((((((AnonymousClass001.A04(this.callerName, 527) + C18P.A05(this.callerProfile)) * 31) + (this.isVideo ? 1 : 0)) * 31) + C18P.A05(this.backingIdentifier)) * 31) + C18P.A05(this.callerThirdPartyId)) * 31) + C18P.A05(this.groupThreadFbid)) * 31) + C18P.A05(this.callerAvatarImageUri)) * 31) + AbstractC93734aB.A04(this.aliasId);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallMetadata{callerName=");
        sbA0k.append(this.callerName);
        sbA0k.append(",callerProfile=");
        sbA0k.append(this.callerProfile);
        sbA0k.append(",isVideo=");
        sbA0k.append(this.isVideo);
        sbA0k.append(",backingIdentifier=");
        sbA0k.append(this.backingIdentifier);
        sbA0k.append(",callerThirdPartyId=");
        sbA0k.append(this.callerThirdPartyId);
        sbA0k.append(",groupThreadFbid=");
        sbA0k.append(this.groupThreadFbid);
        sbA0k.append(",callerAvatarImageUri=");
        sbA0k.append(this.callerAvatarImageUri);
        sbA0k.append(",aliasId=");
        return AbstractC165647oU.A0b(this.aliasId, sbA0k);
    }
}
