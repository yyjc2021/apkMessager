package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C1RM;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchMediaMetadata {
    public static InterfaceC881448s CONVERTER = new C36502HVw(5);
    public static long sMcfTypeId;
    public final boolean containsLicensedMusic;
    public final String contentRating;
    public final String dashManifest;
    public final long durationMs;
    public final boolean isLive;
    public final boolean isReel;
    public final boolean isReportable;
    public final float mediaAspectRatio;
    public final String mediaSubtitle;
    public final String mediaTitle;
    public final String mediaURL;
    public final String ownerAvatarURL;
    public final String ownerName;
    public final CowatchReelsMediaInfoModel reelsMediaMetadata;

    public CowatchMediaMetadata(String str, String str2, boolean z, long j, float f, String str3, String str4, boolean z2, boolean z3, String str5, boolean z4, String str6, String str7, CowatchReelsMediaInfoModel cowatchReelsMediaInfoModel) {
        AbstractC165607oQ.A1W(z);
        C1RM.A00(Long.valueOf(j));
        AbstractC165627oS.A1S(Float.valueOf(f), z2);
        AbstractC165627oS.A1S(Boolean.valueOf(z3), z4);
        this.mediaURL = str;
        this.dashManifest = str2;
        this.isLive = z;
        this.durationMs = j;
        this.mediaAspectRatio = f;
        this.mediaTitle = str3;
        this.mediaSubtitle = str4;
        this.containsLicensedMusic = z2;
        this.isReportable = z3;
        this.contentRating = str5;
        this.isReel = z4;
        this.ownerName = str6;
        this.ownerAvatarURL = str7;
        this.reelsMediaMetadata = cowatchReelsMediaInfoModel;
    }

    public static native CowatchMediaMetadata createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchMediaMetadata) {
                CowatchMediaMetadata cowatchMediaMetadata = (CowatchMediaMetadata) obj;
                String str = this.mediaURL;
                String str2 = cowatchMediaMetadata.mediaURL;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.dashManifest;
                    String str4 = cowatchMediaMetadata.dashManifest;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    if (this.isLive == cowatchMediaMetadata.isLive && this.durationMs == cowatchMediaMetadata.durationMs && this.mediaAspectRatio == cowatchMediaMetadata.mediaAspectRatio) {
                        String str5 = this.mediaTitle;
                        String str6 = cowatchMediaMetadata.mediaTitle;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        String str7 = this.mediaSubtitle;
                        String str8 = cowatchMediaMetadata.mediaSubtitle;
                        if (str7 == null) {
                            if (str8 != null) {
                                return false;
                            }
                        } else if (str7.equals(str8)) {
                        }
                        if (this.containsLicensedMusic == cowatchMediaMetadata.containsLicensedMusic && this.isReportable == cowatchMediaMetadata.isReportable) {
                            String str9 = this.contentRating;
                            String str10 = cowatchMediaMetadata.contentRating;
                            if (str9 == null) {
                                if (str10 != null) {
                                    return false;
                                }
                            } else if (str9.equals(str10)) {
                            }
                            if (this.isReel == cowatchMediaMetadata.isReel) {
                                String str11 = this.ownerName;
                                String str12 = cowatchMediaMetadata.ownerName;
                                if (str11 == null) {
                                    if (str12 != null) {
                                        return false;
                                    }
                                } else if (str11.equals(str12)) {
                                }
                                String str13 = this.ownerAvatarURL;
                                String str14 = cowatchMediaMetadata.ownerAvatarURL;
                                if (str13 == null) {
                                    if (str14 != null) {
                                        return false;
                                    }
                                } else if (str13.equals(str14)) {
                                }
                                CowatchReelsMediaInfoModel cowatchReelsMediaInfoModel = this.reelsMediaMetadata;
                                CowatchReelsMediaInfoModel cowatchReelsMediaInfoModel2 = cowatchMediaMetadata.reelsMediaMetadata;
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
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((C18N.A01(AbstractC22364AkP.A00(this.durationMs, (((((527 + C18P.A05(this.mediaURL)) * 31) + C18P.A05(this.dashManifest)) * 31) + (this.isLive ? 1 : 0)) * 31), this.mediaAspectRatio) + C18P.A05(this.mediaTitle)) * 31) + C18P.A05(this.mediaSubtitle)) * 31) + (this.containsLicensedMusic ? 1 : 0)) * 31) + (this.isReportable ? 1 : 0)) * 31) + C18P.A05(this.contentRating)) * 31) + (this.isReel ? 1 : 0)) * 31) + C18P.A05(this.ownerName)) * 31) + C18P.A05(this.ownerAvatarURL)) * 31) + AbstractC93734aB.A02(this.reelsMediaMetadata);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchMediaMetadata{mediaURL=");
        sbA0k.append(this.mediaURL);
        sbA0k.append(",dashManifest=");
        sbA0k.append(this.dashManifest);
        sbA0k.append(",isLive=");
        sbA0k.append(this.isLive);
        sbA0k.append(",durationMs=");
        sbA0k.append(this.durationMs);
        sbA0k.append(",mediaAspectRatio=");
        sbA0k.append(this.mediaAspectRatio);
        sbA0k.append(",mediaTitle=");
        sbA0k.append(this.mediaTitle);
        sbA0k.append(",mediaSubtitle=");
        sbA0k.append(this.mediaSubtitle);
        sbA0k.append(",containsLicensedMusic=");
        sbA0k.append(this.containsLicensedMusic);
        sbA0k.append(",isReportable=");
        sbA0k.append(this.isReportable);
        sbA0k.append(",contentRating=");
        sbA0k.append(this.contentRating);
        sbA0k.append(",isReel=");
        sbA0k.append(this.isReel);
        sbA0k.append(",ownerName=");
        sbA0k.append(this.ownerName);
        sbA0k.append(",ownerAvatarURL=");
        sbA0k.append(this.ownerAvatarURL);
        sbA0k.append(",reelsMediaMetadata=");
        return AbstractC165637oT.A0v(this.reelsMediaMetadata, sbA0k);
    }
}
