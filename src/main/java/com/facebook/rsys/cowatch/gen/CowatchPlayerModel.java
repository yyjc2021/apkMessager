package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C1RM;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchPlayerModel {
    public static InterfaceC881448s CONVERTER = new C36502HVw(9);
    public static long sMcfTypeId;
    public final CowatchAdminMessageModel adminMessage;
    public final CowatchCaptionLocale captionSelectedLanguage;
    public final int contentAvailability;
    public final CowatchPlayerInternalModel internal;
    public final CowatchPlayerIosModel iosModel;
    public final boolean isStartedFromAutoplay;
    public final String mediaID;
    public final CowatchMediaInfoModel mediaInfo;
    public final int mediaPlaybackState;
    public final long mediaPositionMs;
    public final String mediaSource;
    public final CowatchSuggestedContentQueueModel suggestedContentQueue;

    public CowatchPlayerModel(String str, String str2, int i, long j, CowatchCaptionLocale cowatchCaptionLocale, CowatchMediaInfoModel cowatchMediaInfoModel, CowatchAdminMessageModel cowatchAdminMessageModel, int i2, CowatchPlayerIosModel cowatchPlayerIosModel, boolean z, CowatchPlayerInternalModel cowatchPlayerInternalModel, CowatchSuggestedContentQueueModel cowatchSuggestedContentQueueModel) {
        C1RM.A00(Integer.valueOf(i));
        AbstractC165627oS.A1Q(Long.valueOf(j), i2);
        AbstractC165627oS.A1S(cowatchPlayerIosModel, z);
        C1RM.A00(cowatchPlayerInternalModel);
        this.mediaID = str;
        this.mediaSource = str2;
        this.mediaPlaybackState = i;
        this.mediaPositionMs = j;
        this.captionSelectedLanguage = cowatchCaptionLocale;
        this.mediaInfo = cowatchMediaInfoModel;
        this.adminMessage = cowatchAdminMessageModel;
        this.contentAvailability = i2;
        this.iosModel = cowatchPlayerIosModel;
        this.isStartedFromAutoplay = z;
        this.internal = cowatchPlayerInternalModel;
        this.suggestedContentQueue = cowatchSuggestedContentQueueModel;
    }

    public static native CowatchPlayerModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchPlayerModel) {
                CowatchPlayerModel cowatchPlayerModel = (CowatchPlayerModel) obj;
                String str = this.mediaID;
                String str2 = cowatchPlayerModel.mediaID;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.mediaSource;
                    String str4 = cowatchPlayerModel.mediaSource;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    if (this.mediaPlaybackState == cowatchPlayerModel.mediaPlaybackState && this.mediaPositionMs == cowatchPlayerModel.mediaPositionMs) {
                        CowatchCaptionLocale cowatchCaptionLocale = this.captionSelectedLanguage;
                        CowatchCaptionLocale cowatchCaptionLocale2 = cowatchPlayerModel.captionSelectedLanguage;
                        if (cowatchCaptionLocale == null) {
                            if (cowatchCaptionLocale2 != null) {
                                return false;
                            }
                        } else if (cowatchCaptionLocale.equals(cowatchCaptionLocale2)) {
                        }
                        CowatchMediaInfoModel cowatchMediaInfoModel = this.mediaInfo;
                        CowatchMediaInfoModel cowatchMediaInfoModel2 = cowatchPlayerModel.mediaInfo;
                        if (cowatchMediaInfoModel == null) {
                            if (cowatchMediaInfoModel2 != null) {
                                return false;
                            }
                        } else if (cowatchMediaInfoModel.equals(cowatchMediaInfoModel2)) {
                        }
                        CowatchAdminMessageModel cowatchAdminMessageModel = this.adminMessage;
                        CowatchAdminMessageModel cowatchAdminMessageModel2 = cowatchPlayerModel.adminMessage;
                        if (cowatchAdminMessageModel == null) {
                            if (cowatchAdminMessageModel2 != null) {
                                return false;
                            }
                        } else if (cowatchAdminMessageModel.equals(cowatchAdminMessageModel2)) {
                        }
                        if (this.contentAvailability == cowatchPlayerModel.contentAvailability && this.iosModel.equals(cowatchPlayerModel.iosModel) && this.isStartedFromAutoplay == cowatchPlayerModel.isStartedFromAutoplay && this.internal.equals(cowatchPlayerModel.internal)) {
                            CowatchSuggestedContentQueueModel cowatchSuggestedContentQueueModel = this.suggestedContentQueue;
                            CowatchSuggestedContentQueueModel cowatchSuggestedContentQueueModel2 = cowatchPlayerModel.suggestedContentQueue;
                            if (cowatchSuggestedContentQueueModel == null) {
                                if (cowatchSuggestedContentQueueModel2 != null) {
                                    return false;
                                }
                            } else if (cowatchSuggestedContentQueueModel.equals(cowatchSuggestedContentQueueModel2)) {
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
        return AnonymousClass002.A03(this.internal, (AnonymousClass002.A03(this.iosModel, (((((((AbstractC22364AkP.A00(this.mediaPositionMs, (((((527 + C18P.A05(this.mediaID)) * 31) + C18P.A05(this.mediaSource)) * 31) + this.mediaPlaybackState) * 31) + AnonymousClass001.A00(this.captionSelectedLanguage)) * 31) + AnonymousClass001.A00(this.mediaInfo)) * 31) + AnonymousClass001.A00(this.adminMessage)) * 31) + this.contentAvailability) * 31) + (this.isStartedFromAutoplay ? 1 : 0)) * 31) + AbstractC93734aB.A02(this.suggestedContentQueue);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchPlayerModel{mediaID=");
        sbA0k.append(this.mediaID);
        sbA0k.append(",mediaSource=");
        sbA0k.append(this.mediaSource);
        sbA0k.append(",mediaPlaybackState=");
        sbA0k.append(this.mediaPlaybackState);
        sbA0k.append(",mediaPositionMs=");
        sbA0k.append(this.mediaPositionMs);
        sbA0k.append(",captionSelectedLanguage=");
        sbA0k.append(this.captionSelectedLanguage);
        sbA0k.append(",mediaInfo=");
        sbA0k.append(this.mediaInfo);
        sbA0k.append(",adminMessage=");
        sbA0k.append(this.adminMessage);
        sbA0k.append(",contentAvailability=");
        sbA0k.append(this.contentAvailability);
        sbA0k.append(",iosModel=");
        sbA0k.append(this.iosModel);
        sbA0k.append(",isStartedFromAutoplay=");
        sbA0k.append(this.isStartedFromAutoplay);
        sbA0k.append(",internal=");
        sbA0k.append(this.internal);
        sbA0k.append(",suggestedContentQueue=");
        return AbstractC165637oT.A0v(this.suggestedContentQueue, sbA0k);
    }
}
