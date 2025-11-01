package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C1RM;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchMediaModel {
    public static InterfaceC881448s CONVERTER = new C36502HVw(6);
    public static long sMcfTypeId;
    public final boolean containsLicensedMusic;
    public final String dashManifest;
    public final long expirationTimestampMs;
    public final CowatchExternalMediaConfig externalMediaConfig;
    public final boolean isLive;
    public final String logInfo;
    public final float mediaAspectRatio;
    public final String mediaAuthor;
    public final String mediaDescription;
    public final String mediaFallbackURL;
    public final String mediaID;
    public final long mediaLastWatchedPositionMs;
    public final String mediaRankingRequestId;
    public final String mediaSource;
    public final long mediaStartPlayPositionMs;
    public final String mediaSubtitle;
    public final String mediaTitle;
    public final int mediaType;
    public final String mediaURL;
    public final boolean ownerIsVerified;
    public final long playableDurationMs;
    public final int tapAction;
    public final String thumbnailURL;
    public final String tracking;

    public CowatchMediaModel(String str, String str2, String str3, float f, String str4, int i, String str5, String str6, String str7, String str8, String str9, String str10, long j, long j2, long j3, boolean z, boolean z2, String str11, boolean z3, String str12, int i2, String str13, long j4, CowatchExternalMediaConfig cowatchExternalMediaConfig) {
        C1RM.A00(str);
        C1RM.A00(str2);
        AbstractC165627oS.A1Q(Float.valueOf(f), i);
        AbstractC165647oU.A0m(j, j2);
        AbstractC165627oS.A1S(Long.valueOf(j3), z);
        AbstractC165627oS.A1S(Boolean.valueOf(z2), z3);
        C1RM.A00(Integer.valueOf(i2));
        C1RM.A00(Long.valueOf(j4));
        this.mediaID = str;
        this.mediaSource = str2;
        this.mediaURL = str3;
        this.mediaAspectRatio = f;
        this.dashManifest = str4;
        this.mediaType = i;
        this.thumbnailURL = str5;
        this.mediaTitle = str6;
        this.mediaAuthor = str7;
        this.mediaSubtitle = str8;
        this.mediaDescription = str9;
        this.mediaFallbackURL = str10;
        this.expirationTimestampMs = j;
        this.playableDurationMs = j2;
        this.mediaLastWatchedPositionMs = j3;
        this.ownerIsVerified = z;
        this.isLive = z2;
        this.mediaRankingRequestId = str11;
        this.containsLicensedMusic = z3;
        this.logInfo = str12;
        this.tapAction = i2;
        this.tracking = str13;
        this.mediaStartPlayPositionMs = j4;
        this.externalMediaConfig = cowatchExternalMediaConfig;
    }

    public static native CowatchMediaModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchMediaModel) {
                CowatchMediaModel cowatchMediaModel = (CowatchMediaModel) obj;
                if (this.mediaID.equals(cowatchMediaModel.mediaID) && this.mediaSource.equals(cowatchMediaModel.mediaSource)) {
                    String str = this.mediaURL;
                    String str2 = cowatchMediaModel.mediaURL;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.mediaAspectRatio == cowatchMediaModel.mediaAspectRatio) {
                            String str3 = this.dashManifest;
                            String str4 = cowatchMediaModel.dashManifest;
                            if (str3 == null) {
                                if (str4 != null) {
                                    return false;
                                }
                            } else if (str3.equals(str4)) {
                            }
                            if (this.mediaType == cowatchMediaModel.mediaType) {
                                String str5 = this.thumbnailURL;
                                String str6 = cowatchMediaModel.thumbnailURL;
                                if (str5 == null) {
                                    if (str6 != null) {
                                        return false;
                                    }
                                } else if (str5.equals(str6)) {
                                }
                                String str7 = this.mediaTitle;
                                String str8 = cowatchMediaModel.mediaTitle;
                                if (str7 == null) {
                                    if (str8 != null) {
                                        return false;
                                    }
                                } else if (str7.equals(str8)) {
                                }
                                String str9 = this.mediaAuthor;
                                String str10 = cowatchMediaModel.mediaAuthor;
                                if (str9 == null) {
                                    if (str10 != null) {
                                        return false;
                                    }
                                } else if (str9.equals(str10)) {
                                }
                                String str11 = this.mediaSubtitle;
                                String str12 = cowatchMediaModel.mediaSubtitle;
                                if (str11 == null) {
                                    if (str12 != null) {
                                        return false;
                                    }
                                } else if (str11.equals(str12)) {
                                }
                                String str13 = this.mediaDescription;
                                String str14 = cowatchMediaModel.mediaDescription;
                                if (str13 == null) {
                                    if (str14 != null) {
                                        return false;
                                    }
                                } else if (str13.equals(str14)) {
                                }
                                String str15 = this.mediaFallbackURL;
                                String str16 = cowatchMediaModel.mediaFallbackURL;
                                if (str15 == null) {
                                    if (str16 != null) {
                                        return false;
                                    }
                                } else if (str15.equals(str16)) {
                                }
                                if (this.expirationTimestampMs == cowatchMediaModel.expirationTimestampMs && this.playableDurationMs == cowatchMediaModel.playableDurationMs && this.mediaLastWatchedPositionMs == cowatchMediaModel.mediaLastWatchedPositionMs && this.ownerIsVerified == cowatchMediaModel.ownerIsVerified && this.isLive == cowatchMediaModel.isLive) {
                                    String str17 = this.mediaRankingRequestId;
                                    String str18 = cowatchMediaModel.mediaRankingRequestId;
                                    if (str17 == null) {
                                        if (str18 != null) {
                                            return false;
                                        }
                                    } else if (str17.equals(str18)) {
                                    }
                                    if (this.containsLicensedMusic == cowatchMediaModel.containsLicensedMusic) {
                                        String str19 = this.logInfo;
                                        String str20 = cowatchMediaModel.logInfo;
                                        if (str19 == null) {
                                            if (str20 != null) {
                                                return false;
                                            }
                                        } else if (str19.equals(str20)) {
                                        }
                                        if (this.tapAction == cowatchMediaModel.tapAction) {
                                            String str21 = this.tracking;
                                            String str22 = cowatchMediaModel.tracking;
                                            if (str21 == null) {
                                                if (str22 != null) {
                                                    return false;
                                                }
                                            } else if (str21.equals(str22)) {
                                            }
                                            if (this.mediaStartPlayPositionMs == cowatchMediaModel.mediaStartPlayPositionMs) {
                                                CowatchExternalMediaConfig cowatchExternalMediaConfig = this.externalMediaConfig;
                                                CowatchExternalMediaConfig cowatchExternalMediaConfig2 = cowatchMediaModel.externalMediaConfig;
                                                if (cowatchExternalMediaConfig == null) {
                                                    if (cowatchExternalMediaConfig2 != null) {
                                                        return false;
                                                    }
                                                } else if (cowatchExternalMediaConfig.equals(cowatchExternalMediaConfig2)) {
                                                }
                                            }
                                        }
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
        return AnonymousClass002.A01(this.mediaStartPlayPositionMs, (((((((((((((AnonymousClass002.A01(this.mediaLastWatchedPositionMs, AnonymousClass002.A01(this.playableDurationMs, AnonymousClass002.A01(this.expirationTimestampMs, (((((((((((((((C18N.A01((AnonymousClass001.A04(this.mediaSource, AnonymousClass001.A04(this.mediaID, 527)) + C18P.A05(this.mediaURL)) * 31, this.mediaAspectRatio) + C18P.A05(this.dashManifest)) * 31) + this.mediaType) * 31) + C18P.A05(this.thumbnailURL)) * 31) + C18P.A05(this.mediaTitle)) * 31) + C18P.A05(this.mediaAuthor)) * 31) + C18P.A05(this.mediaSubtitle)) * 31) + C18P.A05(this.mediaDescription)) * 31) + C18P.A05(this.mediaFallbackURL)) * 31))) + (this.ownerIsVerified ? 1 : 0)) * 31) + (this.isLive ? 1 : 0)) * 31) + C18P.A05(this.mediaRankingRequestId)) * 31) + (this.containsLicensedMusic ? 1 : 0)) * 31) + C18P.A05(this.logInfo)) * 31) + this.tapAction) * 31) + C18P.A05(this.tracking)) * 31) + AbstractC93734aB.A02(this.externalMediaConfig);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchMediaModel{mediaID=");
        sbA0k.append(this.mediaID);
        sbA0k.append(",mediaSource=");
        sbA0k.append(this.mediaSource);
        sbA0k.append(",mediaURL=");
        sbA0k.append(this.mediaURL);
        sbA0k.append(",mediaAspectRatio=");
        sbA0k.append(this.mediaAspectRatio);
        sbA0k.append(",dashManifest=");
        sbA0k.append(this.dashManifest);
        sbA0k.append(",mediaType=");
        sbA0k.append(this.mediaType);
        sbA0k.append(",thumbnailURL=");
        sbA0k.append(this.thumbnailURL);
        sbA0k.append(",mediaTitle=");
        sbA0k.append(this.mediaTitle);
        sbA0k.append(",mediaAuthor=");
        sbA0k.append(this.mediaAuthor);
        sbA0k.append(",mediaSubtitle=");
        sbA0k.append(this.mediaSubtitle);
        sbA0k.append(",mediaDescription=");
        sbA0k.append(this.mediaDescription);
        sbA0k.append(",mediaFallbackURL=");
        sbA0k.append(this.mediaFallbackURL);
        sbA0k.append(",expirationTimestampMs=");
        sbA0k.append(this.expirationTimestampMs);
        sbA0k.append(",playableDurationMs=");
        sbA0k.append(this.playableDurationMs);
        sbA0k.append(",mediaLastWatchedPositionMs=");
        sbA0k.append(this.mediaLastWatchedPositionMs);
        sbA0k.append(",ownerIsVerified=");
        sbA0k.append(this.ownerIsVerified);
        sbA0k.append(",isLive=");
        sbA0k.append(this.isLive);
        sbA0k.append(",mediaRankingRequestId=");
        sbA0k.append(this.mediaRankingRequestId);
        sbA0k.append(",containsLicensedMusic=");
        sbA0k.append(this.containsLicensedMusic);
        sbA0k.append(",logInfo=");
        sbA0k.append(this.logInfo);
        sbA0k.append(",tapAction=");
        sbA0k.append(this.tapAction);
        sbA0k.append(",tracking=");
        sbA0k.append(this.tracking);
        sbA0k.append(",mediaStartPlayPositionMs=");
        sbA0k.append(this.mediaStartPlayPositionMs);
        sbA0k.append(",externalMediaConfig=");
        return AbstractC165637oT.A0v(this.externalMediaConfig, sbA0k);
    }
}
