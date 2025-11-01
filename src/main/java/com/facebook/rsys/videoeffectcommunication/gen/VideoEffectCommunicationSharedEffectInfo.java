package com.facebook.rsys.videoeffectcommunication.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C18P;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class VideoEffectCommunicationSharedEffectInfo {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(87);
    public static long sMcfTypeId;
    public final VideoEffectCommunicationAdditionalEffectInfo additionalInfo;
    public final boolean applyOnJoin;
    public final String cryptoHash;
    public final long effectId;
    public final String effectName;
    public final String effectThumbnailUri;
    public final int effectType;
    public final String initiatorId;
    public final String initiatorName;
    public final boolean synchronizedStart;
    public final boolean synchronizedStop;

    public VideoEffectCommunicationSharedEffectInfo(long j, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, boolean z3, int i, VideoEffectCommunicationAdditionalEffectInfo videoEffectCommunicationAdditionalEffectInfo) {
        AbstractC165627oS.A1S(Long.valueOf(j), z);
        AbstractC165607oQ.A1W(z2);
        AbstractC165627oS.A1Q(Boolean.valueOf(z3), i);
        this.effectId = j;
        this.effectName = str;
        this.effectThumbnailUri = str2;
        this.initiatorId = str3;
        this.initiatorName = str4;
        this.cryptoHash = str5;
        this.synchronizedStart = z;
        this.synchronizedStop = z2;
        this.applyOnJoin = z3;
        this.effectType = i;
        this.additionalInfo = videoEffectCommunicationAdditionalEffectInfo;
    }

    public static native VideoEffectCommunicationSharedEffectInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoEffectCommunicationSharedEffectInfo) {
                VideoEffectCommunicationSharedEffectInfo videoEffectCommunicationSharedEffectInfo = (VideoEffectCommunicationSharedEffectInfo) obj;
                if (this.effectId == videoEffectCommunicationSharedEffectInfo.effectId) {
                    String str = this.effectName;
                    String str2 = videoEffectCommunicationSharedEffectInfo.effectName;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.effectThumbnailUri;
                        String str4 = videoEffectCommunicationSharedEffectInfo.effectThumbnailUri;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.initiatorId;
                        String str6 = videoEffectCommunicationSharedEffectInfo.initiatorId;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        String str7 = this.initiatorName;
                        String str8 = videoEffectCommunicationSharedEffectInfo.initiatorName;
                        if (str7 == null) {
                            if (str8 != null) {
                                return false;
                            }
                        } else if (str7.equals(str8)) {
                        }
                        String str9 = this.cryptoHash;
                        String str10 = videoEffectCommunicationSharedEffectInfo.cryptoHash;
                        if (str9 == null) {
                            if (str10 != null) {
                                return false;
                            }
                        } else if (str9.equals(str10)) {
                        }
                        if (this.synchronizedStart == videoEffectCommunicationSharedEffectInfo.synchronizedStart && this.synchronizedStop == videoEffectCommunicationSharedEffectInfo.synchronizedStop && this.applyOnJoin == videoEffectCommunicationSharedEffectInfo.applyOnJoin && this.effectType == videoEffectCommunicationSharedEffectInfo.effectType) {
                            VideoEffectCommunicationAdditionalEffectInfo videoEffectCommunicationAdditionalEffectInfo = this.additionalInfo;
                            VideoEffectCommunicationAdditionalEffectInfo videoEffectCommunicationAdditionalEffectInfo2 = videoEffectCommunicationSharedEffectInfo.additionalInfo;
                            if (videoEffectCommunicationAdditionalEffectInfo == null) {
                                if (videoEffectCommunicationAdditionalEffectInfo2 != null) {
                                    return false;
                                }
                            } else if (videoEffectCommunicationAdditionalEffectInfo.equals(videoEffectCommunicationAdditionalEffectInfo2)) {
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
        return ((((((((((((((((((AnonymousClass002.A01(this.effectId, 527) + C18P.A05(this.effectName)) * 31) + C18P.A05(this.effectThumbnailUri)) * 31) + C18P.A05(this.initiatorId)) * 31) + C18P.A05(this.initiatorName)) * 31) + C18P.A05(this.cryptoHash)) * 31) + (this.synchronizedStart ? 1 : 0)) * 31) + (this.synchronizedStop ? 1 : 0)) * 31) + (this.applyOnJoin ? 1 : 0)) * 31) + this.effectType) * 31) + AbstractC93734aB.A02(this.additionalInfo);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoEffectCommunicationSharedEffectInfo{effectId=");
        sbA0k.append(this.effectId);
        sbA0k.append(",effectName=");
        sbA0k.append(this.effectName);
        sbA0k.append(",effectThumbnailUri=");
        sbA0k.append(this.effectThumbnailUri);
        sbA0k.append(",initiatorId=");
        sbA0k.append(this.initiatorId);
        sbA0k.append(",initiatorName=");
        sbA0k.append(this.initiatorName);
        sbA0k.append(",cryptoHash=");
        sbA0k.append(this.cryptoHash);
        sbA0k.append(",synchronizedStart=");
        sbA0k.append(this.synchronizedStart);
        sbA0k.append(",synchronizedStop=");
        sbA0k.append(this.synchronizedStop);
        sbA0k.append(",applyOnJoin=");
        sbA0k.append(this.applyOnJoin);
        sbA0k.append(",effectType=");
        sbA0k.append(this.effectType);
        sbA0k.append(",additionalInfo=");
        return AbstractC165637oT.A0v(this.additionalInfo, sbA0k);
    }
}
