package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C1RM;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchReelsMediaInfoModel {
    public static InterfaceC881448s CONVERTER = new C36502HVw(10);
    public static long sMcfTypeId;
    public final String commentCount;
    public final String effectsTitle;
    public final String effectsUri;
    public final ArrayList hashtags;
    public final boolean isViewerLiked;
    public final String likeCount;
    public final String musicAlbumArtUri;
    public final String musicTitle;
    public final String privacyScopeImage;
    public final String privacyScopeLabel;
    public final int reelsMediaSource;
    public final String shareCount;

    public CowatchReelsMediaInfoModel(String str, String str2, String str3, String str4, ArrayList arrayList, String str5, String str6, int i, String str7, String str8, String str9, boolean z) {
        C1RM.A00(arrayList);
        AbstractC165627oS.A1S(Integer.valueOf(i), z);
        this.musicTitle = str;
        this.musicAlbumArtUri = str2;
        this.effectsTitle = str3;
        this.effectsUri = str4;
        this.hashtags = arrayList;
        this.privacyScopeLabel = str5;
        this.privacyScopeImage = str6;
        this.reelsMediaSource = i;
        this.likeCount = str7;
        this.commentCount = str8;
        this.shareCount = str9;
        this.isViewerLiked = z;
    }

    public static native CowatchReelsMediaInfoModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchReelsMediaInfoModel) {
                CowatchReelsMediaInfoModel cowatchReelsMediaInfoModel = (CowatchReelsMediaInfoModel) obj;
                String str = this.musicTitle;
                String str2 = cowatchReelsMediaInfoModel.musicTitle;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.musicAlbumArtUri;
                    String str4 = cowatchReelsMediaInfoModel.musicAlbumArtUri;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    String str5 = this.effectsTitle;
                    String str6 = cowatchReelsMediaInfoModel.effectsTitle;
                    if (str5 == null) {
                        if (str6 != null) {
                            return false;
                        }
                    } else if (str5.equals(str6)) {
                    }
                    String str7 = this.effectsUri;
                    String str8 = cowatchReelsMediaInfoModel.effectsUri;
                    if (str7 == null) {
                        if (str8 != null) {
                            return false;
                        }
                    } else if (str7.equals(str8)) {
                    }
                    if (this.hashtags.equals(cowatchReelsMediaInfoModel.hashtags)) {
                        String str9 = this.privacyScopeLabel;
                        String str10 = cowatchReelsMediaInfoModel.privacyScopeLabel;
                        if (str9 == null) {
                            if (str10 != null) {
                                return false;
                            }
                        } else if (str9.equals(str10)) {
                        }
                        String str11 = this.privacyScopeImage;
                        String str12 = cowatchReelsMediaInfoModel.privacyScopeImage;
                        if (str11 == null) {
                            if (str12 != null) {
                                return false;
                            }
                        } else if (str11.equals(str12)) {
                        }
                        if (this.reelsMediaSource == cowatchReelsMediaInfoModel.reelsMediaSource) {
                            String str13 = this.likeCount;
                            String str14 = cowatchReelsMediaInfoModel.likeCount;
                            if (str13 == null) {
                                if (str14 != null) {
                                    return false;
                                }
                            } else if (str13.equals(str14)) {
                            }
                            String str15 = this.commentCount;
                            String str16 = cowatchReelsMediaInfoModel.commentCount;
                            if (str15 == null) {
                                if (str16 != null) {
                                    return false;
                                }
                            } else if (str15.equals(str16)) {
                            }
                            String str17 = this.shareCount;
                            String str18 = cowatchReelsMediaInfoModel.shareCount;
                            if (str17 == null) {
                                if (str18 != null) {
                                    return false;
                                }
                            } else if (str17.equals(str18)) {
                            }
                            if (this.isViewerLiked == cowatchReelsMediaInfoModel.isViewerLiked) {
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
        return ((((((((((((AnonymousClass002.A03(this.hashtags, (((((((527 + C18P.A05(this.musicTitle)) * 31) + C18P.A05(this.musicAlbumArtUri)) * 31) + C18P.A05(this.effectsTitle)) * 31) + C18P.A05(this.effectsUri)) * 31) + C18P.A05(this.privacyScopeLabel)) * 31) + C18P.A05(this.privacyScopeImage)) * 31) + this.reelsMediaSource) * 31) + C18P.A05(this.likeCount)) * 31) + C18P.A05(this.commentCount)) * 31) + AbstractC93734aB.A04(this.shareCount)) * 31) + (this.isViewerLiked ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchReelsMediaInfoModel{musicTitle=");
        sbA0k.append(this.musicTitle);
        sbA0k.append(",musicAlbumArtUri=");
        sbA0k.append(this.musicAlbumArtUri);
        sbA0k.append(",effectsTitle=");
        sbA0k.append(this.effectsTitle);
        sbA0k.append(",effectsUri=");
        sbA0k.append(this.effectsUri);
        sbA0k.append(",hashtags=");
        sbA0k.append(this.hashtags);
        sbA0k.append(",privacyScopeLabel=");
        sbA0k.append(this.privacyScopeLabel);
        sbA0k.append(",privacyScopeImage=");
        sbA0k.append(this.privacyScopeImage);
        sbA0k.append(",reelsMediaSource=");
        sbA0k.append(this.reelsMediaSource);
        sbA0k.append(",likeCount=");
        sbA0k.append(this.likeCount);
        sbA0k.append(",commentCount=");
        sbA0k.append(this.commentCount);
        sbA0k.append(",shareCount=");
        sbA0k.append(this.shareCount);
        sbA0k.append(",isViewerLiked=");
        return AbstractC165647oU.A0c(sbA0k, this.isViewerLiked);
    }
}
