package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165607oQ;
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
public class CowatchMediaInfoModel {
    public static InterfaceC881448s CONVERTER = new C36502HVw(4);
    public static long sMcfTypeId;
    public final ArrayList captionAvailableLanguages;
    public final boolean containsLicensedMusic;
    public final String contentRating;
    public final String dashManifest;
    public final long durationMs;
    public final long expirationTimestampMs;
    public final boolean isLive;
    public final boolean isNonInteractable;
    public final boolean isReel;
    public final boolean isReportable;
    public final float mediaAspectRatio;
    public final String mediaFallbackURL;
    public final String mediaID;
    public final String mediaSource;
    public final String mediaSubtitle;
    public final String mediaTitle;
    public final int mediaType;
    public final String mediaURL;
    public final String ownerAvatarURL;
    public final String ownerId;
    public final String ownerName;
    public final String placeholderMessage;
    public final String placeholderTitle;
    public final CowatchReelsMediaInfoModel reelsMediaInfoModel;
    public final String thumbnailFallbackUrl;
    public final String thumbnailUrl;
    public final long thumbnailUrlExpirationTimestampMs;
    public final String tracking;

    public CowatchMediaInfoModel(String str, String str2, String str3, float f, String str4, String str5, String str6, String str7, String str8, long j, String str9, String str10, String str11, String str12, String str13, String str14, long j2, boolean z, long j3, ArrayList arrayList, int i, boolean z2, boolean z3, String str15, boolean z4, String str16, boolean z5, CowatchReelsMediaInfoModel cowatchReelsMediaInfoModel) {
        C1RM.A00(str);
        C1RM.A00(str2);
        C1RM.A00(Float.valueOf(f));
        AbstractC165647oU.A0m(j, j2);
        AbstractC165607oQ.A1W(z);
        C1RM.A00(Long.valueOf(j3));
        C1RM.A00(arrayList);
        AbstractC165627oS.A1S(Integer.valueOf(i), z2);
        AbstractC165627oS.A1S(Boolean.valueOf(z3), z4);
        AbstractC165607oQ.A1W(z5);
        this.mediaID = str;
        this.mediaSource = str2;
        this.mediaURL = str3;
        this.mediaAspectRatio = f;
        this.dashManifest = str4;
        this.mediaFallbackURL = str5;
        this.ownerName = str6;
        this.ownerAvatarURL = str7;
        this.ownerId = str8;
        this.expirationTimestampMs = j;
        this.mediaTitle = str9;
        this.mediaSubtitle = str10;
        this.placeholderTitle = str11;
        this.placeholderMessage = str12;
        this.thumbnailUrl = str13;
        this.thumbnailFallbackUrl = str14;
        this.thumbnailUrlExpirationTimestampMs = j2;
        this.isLive = z;
        this.durationMs = j3;
        this.captionAvailableLanguages = arrayList;
        this.mediaType = i;
        this.isNonInteractable = z2;
        this.containsLicensedMusic = z3;
        this.contentRating = str15;
        this.isReportable = z4;
        this.tracking = str16;
        this.isReel = z5;
        this.reelsMediaInfoModel = cowatchReelsMediaInfoModel;
    }

    public static native CowatchMediaInfoModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchMediaInfoModel) {
                CowatchMediaInfoModel cowatchMediaInfoModel = (CowatchMediaInfoModel) obj;
                if (this.mediaID.equals(cowatchMediaInfoModel.mediaID) && this.mediaSource.equals(cowatchMediaInfoModel.mediaSource)) {
                    String str = this.mediaURL;
                    String str2 = cowatchMediaInfoModel.mediaURL;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.mediaAspectRatio == cowatchMediaInfoModel.mediaAspectRatio) {
                            String str3 = this.dashManifest;
                            String str4 = cowatchMediaInfoModel.dashManifest;
                            if (str3 == null) {
                                if (str4 != null) {
                                    return false;
                                }
                            } else if (str3.equals(str4)) {
                            }
                            String str5 = this.mediaFallbackURL;
                            String str6 = cowatchMediaInfoModel.mediaFallbackURL;
                            if (str5 == null) {
                                if (str6 != null) {
                                    return false;
                                }
                            } else if (str5.equals(str6)) {
                            }
                            String str7 = this.ownerName;
                            String str8 = cowatchMediaInfoModel.ownerName;
                            if (str7 == null) {
                                if (str8 != null) {
                                    return false;
                                }
                            } else if (str7.equals(str8)) {
                            }
                            String str9 = this.ownerAvatarURL;
                            String str10 = cowatchMediaInfoModel.ownerAvatarURL;
                            if (str9 == null) {
                                if (str10 != null) {
                                    return false;
                                }
                            } else if (str9.equals(str10)) {
                            }
                            String str11 = this.ownerId;
                            String str12 = cowatchMediaInfoModel.ownerId;
                            if (str11 == null) {
                                if (str12 != null) {
                                    return false;
                                }
                            } else if (str11.equals(str12)) {
                            }
                            if (this.expirationTimestampMs == cowatchMediaInfoModel.expirationTimestampMs) {
                                String str13 = this.mediaTitle;
                                String str14 = cowatchMediaInfoModel.mediaTitle;
                                if (str13 == null) {
                                    if (str14 != null) {
                                        return false;
                                    }
                                } else if (str13.equals(str14)) {
                                }
                                String str15 = this.mediaSubtitle;
                                String str16 = cowatchMediaInfoModel.mediaSubtitle;
                                if (str15 == null) {
                                    if (str16 != null) {
                                        return false;
                                    }
                                } else if (str15.equals(str16)) {
                                }
                                String str17 = this.placeholderTitle;
                                String str18 = cowatchMediaInfoModel.placeholderTitle;
                                if (str17 == null) {
                                    if (str18 != null) {
                                        return false;
                                    }
                                } else if (str17.equals(str18)) {
                                }
                                String str19 = this.placeholderMessage;
                                String str20 = cowatchMediaInfoModel.placeholderMessage;
                                if (str19 == null) {
                                    if (str20 != null) {
                                        return false;
                                    }
                                } else if (str19.equals(str20)) {
                                }
                                String str21 = this.thumbnailUrl;
                                String str22 = cowatchMediaInfoModel.thumbnailUrl;
                                if (str21 == null) {
                                    if (str22 != null) {
                                        return false;
                                    }
                                } else if (str21.equals(str22)) {
                                }
                                String str23 = this.thumbnailFallbackUrl;
                                String str24 = cowatchMediaInfoModel.thumbnailFallbackUrl;
                                if (str23 == null) {
                                    if (str24 != null) {
                                        return false;
                                    }
                                } else if (str23.equals(str24)) {
                                }
                                if (this.thumbnailUrlExpirationTimestampMs == cowatchMediaInfoModel.thumbnailUrlExpirationTimestampMs && this.isLive == cowatchMediaInfoModel.isLive && this.durationMs == cowatchMediaInfoModel.durationMs && this.captionAvailableLanguages.equals(cowatchMediaInfoModel.captionAvailableLanguages) && this.mediaType == cowatchMediaInfoModel.mediaType && this.isNonInteractable == cowatchMediaInfoModel.isNonInteractable && this.containsLicensedMusic == cowatchMediaInfoModel.containsLicensedMusic) {
                                    String str25 = this.contentRating;
                                    String str26 = cowatchMediaInfoModel.contentRating;
                                    if (str25 == null) {
                                        if (str26 != null) {
                                            return false;
                                        }
                                    } else if (str25.equals(str26)) {
                                    }
                                    if (this.isReportable == cowatchMediaInfoModel.isReportable) {
                                        String str27 = this.tracking;
                                        String str28 = cowatchMediaInfoModel.tracking;
                                        if (str27 == null) {
                                            if (str28 != null) {
                                                return false;
                                            }
                                        } else if (str27.equals(str28)) {
                                        }
                                        if (this.isReel == cowatchMediaInfoModel.isReel) {
                                            CowatchReelsMediaInfoModel cowatchReelsMediaInfoModel = this.reelsMediaInfoModel;
                                            CowatchReelsMediaInfoModel cowatchReelsMediaInfoModel2 = cowatchMediaInfoModel.reelsMediaInfoModel;
                                            if (cowatchReelsMediaInfoModel == null) {
                                                if (cowatchReelsMediaInfoModel2 != null) {
                                                    return false;
                                                }
                                            } else if (cowatchReelsMediaInfoModel.equals(cowatchReelsMediaInfoModel2)) {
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
        return ((((((((((((((AnonymousClass002.A03(this.captionAvailableLanguages, AnonymousClass002.A01(this.durationMs, (AnonymousClass002.A01(this.thumbnailUrlExpirationTimestampMs, (((((((((((AnonymousClass002.A01(this.expirationTimestampMs, (((((((((C18N.A01((AnonymousClass001.A04(this.mediaSource, AnonymousClass001.A04(this.mediaID, 527)) + C18P.A05(this.mediaURL)) * 31, this.mediaAspectRatio) + C18P.A05(this.dashManifest)) * 31) + C18P.A05(this.mediaFallbackURL)) * 31) + C18P.A05(this.ownerName)) * 31) + C18P.A05(this.ownerAvatarURL)) * 31) + C18P.A05(this.ownerId)) * 31) + C18P.A05(this.mediaTitle)) * 31) + C18P.A05(this.mediaSubtitle)) * 31) + C18P.A05(this.placeholderTitle)) * 31) + C18P.A05(this.placeholderMessage)) * 31) + C18P.A05(this.thumbnailUrl)) * 31) + C18P.A05(this.thumbnailFallbackUrl)) * 31) + (this.isLive ? 1 : 0)) * 31)) + this.mediaType) * 31) + (this.isNonInteractable ? 1 : 0)) * 31) + (this.containsLicensedMusic ? 1 : 0)) * 31) + C18P.A05(this.contentRating)) * 31) + (this.isReportable ? 1 : 0)) * 31) + C18P.A05(this.tracking)) * 31) + (this.isReel ? 1 : 0)) * 31) + AbstractC93734aB.A02(this.reelsMediaInfoModel);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchMediaInfoModel{mediaID=");
        sbA0k.append(this.mediaID);
        sbA0k.append(",mediaSource=");
        sbA0k.append(this.mediaSource);
        sbA0k.append(",mediaURL=");
        sbA0k.append(this.mediaURL);
        sbA0k.append(",mediaAspectRatio=");
        sbA0k.append(this.mediaAspectRatio);
        sbA0k.append(",dashManifest=");
        sbA0k.append(this.dashManifest);
        sbA0k.append(",mediaFallbackURL=");
        sbA0k.append(this.mediaFallbackURL);
        sbA0k.append(",ownerName=");
        sbA0k.append(this.ownerName);
        sbA0k.append(",ownerAvatarURL=");
        sbA0k.append(this.ownerAvatarURL);
        sbA0k.append(",ownerId=");
        sbA0k.append(this.ownerId);
        sbA0k.append(",expirationTimestampMs=");
        sbA0k.append(this.expirationTimestampMs);
        sbA0k.append(",mediaTitle=");
        sbA0k.append(this.mediaTitle);
        sbA0k.append(",mediaSubtitle=");
        sbA0k.append(this.mediaSubtitle);
        sbA0k.append(",placeholderTitle=");
        sbA0k.append(this.placeholderTitle);
        sbA0k.append(",placeholderMessage=");
        sbA0k.append(this.placeholderMessage);
        sbA0k.append(",thumbnailUrl=");
        sbA0k.append(this.thumbnailUrl);
        sbA0k.append(",thumbnailFallbackUrl=");
        sbA0k.append(this.thumbnailFallbackUrl);
        sbA0k.append(",thumbnailUrlExpirationTimestampMs=");
        sbA0k.append(this.thumbnailUrlExpirationTimestampMs);
        sbA0k.append(",isLive=");
        sbA0k.append(this.isLive);
        sbA0k.append(",durationMs=");
        sbA0k.append(this.durationMs);
        sbA0k.append(",captionAvailableLanguages=");
        sbA0k.append(this.captionAvailableLanguages);
        sbA0k.append(",mediaType=");
        sbA0k.append(this.mediaType);
        sbA0k.append(",isNonInteractable=");
        sbA0k.append(this.isNonInteractable);
        sbA0k.append(",containsLicensedMusic=");
        sbA0k.append(this.containsLicensedMusic);
        sbA0k.append(",contentRating=");
        sbA0k.append(this.contentRating);
        sbA0k.append(",isReportable=");
        sbA0k.append(this.isReportable);
        sbA0k.append(",tracking=");
        sbA0k.append(this.tracking);
        sbA0k.append(",isReel=");
        sbA0k.append(this.isReel);
        sbA0k.append(",reelsMediaInfoModel=");
        return AbstractC165637oT.A0v(this.reelsMediaInfoModel, sbA0k);
    }
}
