package com.facebook.rsys.videoeffectcommunication.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class VideoEffectCommunicationGroupEffectSharingState {
    public static InterfaceC881448s CONVERTER = S1J.A00(119);
    public static long sMcfTypeId;
    public final VideoEffectCommunicationSharedEffectInfo effectInfo;
    public final String notificationId;
    public final boolean useEffectMatch;

    public VideoEffectCommunicationGroupEffectSharingState(VideoEffectCommunicationSharedEffectInfo videoEffectCommunicationSharedEffectInfo, String str, boolean z) {
        C1RM.A00(videoEffectCommunicationSharedEffectInfo);
        AbstractC165627oS.A1S(str, z);
        this.effectInfo = videoEffectCommunicationSharedEffectInfo;
        this.notificationId = str;
        this.useEffectMatch = z;
    }

    public static native VideoEffectCommunicationGroupEffectSharingState createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoEffectCommunicationGroupEffectSharingState) {
                VideoEffectCommunicationGroupEffectSharingState videoEffectCommunicationGroupEffectSharingState = (VideoEffectCommunicationGroupEffectSharingState) obj;
                if (!this.effectInfo.equals(videoEffectCommunicationGroupEffectSharingState.effectInfo) || !this.notificationId.equals(videoEffectCommunicationGroupEffectSharingState.notificationId) || this.useEffectMatch != videoEffectCommunicationGroupEffectSharingState.useEffectMatch) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.notificationId, AnonymousClass002.A03(this.effectInfo, 527)) + (this.useEffectMatch ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoEffectCommunicationGroupEffectSharingState{effectInfo=");
        sbA0k.append(this.effectInfo);
        sbA0k.append(",notificationId=");
        sbA0k.append(this.notificationId);
        sbA0k.append(",useEffectMatch=");
        return AbstractC165647oU.A0c(sbA0k, this.useEffectMatch);
    }
}
