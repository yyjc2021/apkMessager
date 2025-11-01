package com.facebook.rsys.callinfo.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18O;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class UserProfile {
    public static InterfaceC881448s CONVERTER = new C187028r1(20);
    public static long sMcfTypeId;
    public final String actorId;
    public final boolean authTypeIsAnonymousUser;
    public final int blockedByViewerStatus;
    public final boolean canViewerMessage;
    public final int capabilities;
    public final long capabilities2;
    public final int contactTypeExact;
    public final String firstName;
    public final int friendshipStatus;
    public final boolean isGuest;
    public final String name;
    public final String profilePictureUrl;
    public final long profilePictureUrlExpirationTimestampMs;
    public final String profilePictureUrlFallback;
    public final String secondaryName;
    public final String thirdPartyId;
    public final String userId;
    public final int userProfileState;

    /* JADX WARN: Removed duplicated region for block: B:56:0x0088 A[PHI: r0
      0x0088: PHI (r0v1 java.lang.Object) = 
      (r0v0 java.lang.Object)
      (r0v3 java.lang.Object)
      (r0v4 java.lang.Object)
      (r0v5 java.lang.Object)
      (r0v6 java.lang.Object)
      (r0v7 java.lang.Object)
      (r0v8 java.lang.Object)
      (r0v9 java.lang.Object)
      (r0v10 java.lang.Object)
     binds: [B:33:0x0007, B:36:0x0011, B:38:0x0019, B:40:0x0021, B:42:0x0029, B:44:0x0031, B:46:0x0039, B:48:0x0041, B:50:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public UserProfile(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, int i2, int i3, String str8, boolean z2, boolean z3, int i4, int i5, long j2) {
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null) {
            C1RM.A00(objValueOf);
        } else if (str != null) {
            objValueOf = Long.valueOf(j);
            if (objValueOf != null && (objValueOf = Boolean.valueOf(z)) != null && (objValueOf = Integer.valueOf(i2)) != null && (objValueOf = Integer.valueOf(i3)) != null && (objValueOf = Boolean.valueOf(z2)) != null && (objValueOf = Boolean.valueOf(z3)) != null && (objValueOf = Integer.valueOf(i4)) != null && (objValueOf = Integer.valueOf(i5)) != null) {
                Long lValueOf = Long.valueOf(j2);
                if (lValueOf != null) {
                    this.userProfileState = i;
                    this.userId = str;
                    this.actorId = str2;
                    this.thirdPartyId = str3;
                    this.firstName = str4;
                    this.name = str5;
                    this.profilePictureUrl = str6;
                    this.profilePictureUrlFallback = str7;
                    this.profilePictureUrlExpirationTimestampMs = j;
                    this.isGuest = z;
                    this.blockedByViewerStatus = i2;
                    this.contactTypeExact = i3;
                    this.secondaryName = str8;
                    this.canViewerMessage = z2;
                    this.authTypeIsAnonymousUser = z3;
                    this.friendshipStatus = i4;
                    this.capabilities = i5;
                    this.capabilities2 = j2;
                    return;
                }
                C1RM.A00(lValueOf);
            }
        } else {
            C1RM.A00(str);
        }
        throw C0RU.createAndThrow();
    }

    public static native UserProfile createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UserProfile) {
                UserProfile userProfile = (UserProfile) obj;
                if (this.userProfileState == userProfile.userProfileState && this.userId.equals(userProfile.userId)) {
                    String str = this.actorId;
                    String str2 = userProfile.actorId;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.thirdPartyId;
                        String str4 = userProfile.thirdPartyId;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.firstName;
                        String str6 = userProfile.firstName;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        String str7 = this.name;
                        String str8 = userProfile.name;
                        if (str7 == null) {
                            if (str8 != null) {
                                return false;
                            }
                        } else if (str7.equals(str8)) {
                        }
                        String str9 = this.profilePictureUrl;
                        String str10 = userProfile.profilePictureUrl;
                        if (str9 == null) {
                            if (str10 != null) {
                                return false;
                            }
                        } else if (str9.equals(str10)) {
                        }
                        String str11 = this.profilePictureUrlFallback;
                        String str12 = userProfile.profilePictureUrlFallback;
                        if (str11 == null) {
                            if (str12 != null) {
                                return false;
                            }
                        } else if (str11.equals(str12)) {
                        }
                        if (this.profilePictureUrlExpirationTimestampMs == userProfile.profilePictureUrlExpirationTimestampMs && this.isGuest == userProfile.isGuest && this.blockedByViewerStatus == userProfile.blockedByViewerStatus && this.contactTypeExact == userProfile.contactTypeExact) {
                            String str13 = this.secondaryName;
                            String str14 = userProfile.secondaryName;
                            if (str13 == null) {
                                if (str14 != null) {
                                    return false;
                                }
                            } else if (str13.equals(str14)) {
                            }
                            if (this.canViewerMessage != userProfile.canViewerMessage || this.authTypeIsAnonymousUser != userProfile.authTypeIsAnonymousUser || this.friendshipStatus != userProfile.friendshipStatus || this.capabilities != userProfile.capabilities || this.capabilities2 != userProfile.capabilities2) {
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
        int iA01 = (((((((((((((((AnonymousClass002.A01(this.profilePictureUrlExpirationTimestampMs, (((((((((((AnonymousClass001.A04(this.userId, (527 + this.userProfileState) * 31) + C18P.A05(this.actorId)) * 31) + C18P.A05(this.thirdPartyId)) * 31) + C18P.A05(this.firstName)) * 31) + C18P.A05(this.name)) * 31) + C18P.A05(this.profilePictureUrl)) * 31) + C18P.A05(this.profilePictureUrlFallback)) * 31) + (this.isGuest ? 1 : 0)) * 31) + this.blockedByViewerStatus) * 31) + this.contactTypeExact) * 31) + AbstractC93734aB.A04(this.secondaryName)) * 31) + (this.canViewerMessage ? 1 : 0)) * 31) + (this.authTypeIsAnonymousUser ? 1 : 0)) * 31) + this.friendshipStatus) * 31) + this.capabilities) * 31;
        long j = this.capabilities2;
        return iA01 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UserProfile{userProfileState=");
        sbA0k.append(this.userProfileState);
        sbA0k.append(",userId=");
        sbA0k.append(this.userId);
        sbA0k.append(",actorId=");
        sbA0k.append(this.actorId);
        sbA0k.append(",thirdPartyId=");
        sbA0k.append(this.thirdPartyId);
        sbA0k.append(",firstName=");
        sbA0k.append(this.firstName);
        sbA0k.append(",name=");
        sbA0k.append(this.name);
        sbA0k.append(",profilePictureUrl=");
        sbA0k.append(this.profilePictureUrl);
        sbA0k.append(",profilePictureUrlFallback=");
        sbA0k.append(this.profilePictureUrlFallback);
        sbA0k.append(",profilePictureUrlExpirationTimestampMs=");
        sbA0k.append(this.profilePictureUrlExpirationTimestampMs);
        sbA0k.append(",isGuest=");
        sbA0k.append(this.isGuest);
        sbA0k.append(",blockedByViewerStatus=");
        sbA0k.append(this.blockedByViewerStatus);
        sbA0k.append(",contactTypeExact=");
        sbA0k.append(this.contactTypeExact);
        sbA0k.append(",secondaryName=");
        sbA0k.append(this.secondaryName);
        sbA0k.append(",canViewerMessage=");
        sbA0k.append(this.canViewerMessage);
        sbA0k.append(",authTypeIsAnonymousUser=");
        sbA0k.append(this.authTypeIsAnonymousUser);
        sbA0k.append(",friendshipStatus=");
        sbA0k.append(this.friendshipStatus);
        sbA0k.append(",capabilities=");
        sbA0k.append(this.capabilities);
        sbA0k.append(",capabilities2=");
        sbA0k.append(this.capabilities2);
        return C18O.A0n(sbA0k);
    }
}
