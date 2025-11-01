package com.facebook.rsys.ended.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class EndedModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(42);
    public static long sMcfTypeId;
    public final boolean canTryAgain;
    public final UnsupportedCapabilityFallbacks fallbacks;
    public final int postCallViewType;
    public final int reason;
    public final boolean remoteEnded;
    public final boolean shouldInformPeer;
    public final boolean shouldTriggerVoicemail;
    public final String subReason;
    public final VideoQuality videoQuality;
    public final VoicemailInfo voicemailInfo;
    public final boolean wasConnected;

    public EndedModel(int i, String str, boolean z, int i2, boolean z2, boolean z3, boolean z4, boolean z5, UnsupportedCapabilityFallbacks unsupportedCapabilityFallbacks, VideoQuality videoQuality, VoicemailInfo voicemailInfo) {
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null) {
            C1RM.A00(objValueOf);
        } else if (str != null) {
            objValueOf = Boolean.valueOf(z);
            if (objValueOf != null && (objValueOf = Integer.valueOf(i2)) != null && (objValueOf = Boolean.valueOf(z2)) != null && (objValueOf = Boolean.valueOf(z3)) != null && (objValueOf = Boolean.valueOf(z4)) != null && (objValueOf = Boolean.valueOf(z5)) != null) {
                this.reason = i;
                this.subReason = str;
                this.wasConnected = z;
                this.postCallViewType = i2;
                this.canTryAgain = z2;
                this.remoteEnded = z3;
                this.shouldInformPeer = z4;
                this.shouldTriggerVoicemail = z5;
                this.fallbacks = unsupportedCapabilityFallbacks;
                this.videoQuality = videoQuality;
                this.voicemailInfo = voicemailInfo;
                return;
            }
            C1RM.A00(objValueOf);
        } else {
            C1RM.A00(str);
        }
        throw C0RU.createAndThrow();
    }

    public static native EndedModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EndedModel) {
                EndedModel endedModel = (EndedModel) obj;
                if (this.reason == endedModel.reason && this.subReason.equals(endedModel.subReason) && this.wasConnected == endedModel.wasConnected && this.postCallViewType == endedModel.postCallViewType && this.canTryAgain == endedModel.canTryAgain && this.remoteEnded == endedModel.remoteEnded && this.shouldInformPeer == endedModel.shouldInformPeer && this.shouldTriggerVoicemail == endedModel.shouldTriggerVoicemail) {
                    UnsupportedCapabilityFallbacks unsupportedCapabilityFallbacks = this.fallbacks;
                    UnsupportedCapabilityFallbacks unsupportedCapabilityFallbacks2 = endedModel.fallbacks;
                    if (unsupportedCapabilityFallbacks != null ? unsupportedCapabilityFallbacks.equals(unsupportedCapabilityFallbacks2) : unsupportedCapabilityFallbacks2 == null) {
                        VideoQuality videoQuality = this.videoQuality;
                        VideoQuality videoQuality2 = endedModel.videoQuality;
                        if (videoQuality == null) {
                            if (videoQuality2 != null) {
                                return false;
                            }
                        } else if (videoQuality.equals(videoQuality2)) {
                        }
                        VoicemailInfo voicemailInfo = this.voicemailInfo;
                        VoicemailInfo voicemailInfo2 = endedModel.voicemailInfo;
                        if (voicemailInfo == null) {
                            if (voicemailInfo2 != null) {
                                return false;
                            }
                        } else if (voicemailInfo.equals(voicemailInfo2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((AnonymousClass001.A04(this.subReason, (527 + this.reason) * 31) + (this.wasConnected ? 1 : 0)) * 31) + this.postCallViewType) * 31) + (this.canTryAgain ? 1 : 0)) * 31) + (this.remoteEnded ? 1 : 0)) * 31) + (this.shouldInformPeer ? 1 : 0)) * 31) + (this.shouldTriggerVoicemail ? 1 : 0)) * 31) + AnonymousClass001.A00(this.fallbacks)) * 31) + AnonymousClass001.A00(this.videoQuality)) * 31) + AbstractC93734aB.A02(this.voicemailInfo);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EndedModel{reason=");
        sbA0k.append(this.reason);
        sbA0k.append(",subReason=");
        sbA0k.append(this.subReason);
        sbA0k.append(",wasConnected=");
        sbA0k.append(this.wasConnected);
        sbA0k.append(",postCallViewType=");
        sbA0k.append(this.postCallViewType);
        sbA0k.append(",canTryAgain=");
        sbA0k.append(this.canTryAgain);
        sbA0k.append(",remoteEnded=");
        sbA0k.append(this.remoteEnded);
        sbA0k.append(",shouldInformPeer=");
        sbA0k.append(this.shouldInformPeer);
        sbA0k.append(",shouldTriggerVoicemail=");
        sbA0k.append(this.shouldTriggerVoicemail);
        sbA0k.append(",fallbacks=");
        sbA0k.append(this.fallbacks);
        sbA0k.append(",videoQuality=");
        sbA0k.append(this.videoQuality);
        sbA0k.append(",voicemailInfo=");
        return AbstractC165637oT.A0v(this.voicemailInfo, sbA0k);
    }
}
