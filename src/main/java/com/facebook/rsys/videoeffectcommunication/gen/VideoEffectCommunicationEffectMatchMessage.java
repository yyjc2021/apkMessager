package com.facebook.rsys.videoeffectcommunication.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Map;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;

/* loaded from: classes5.dex */
public class VideoEffectCommunicationEffectMatchMessage {
    public final long activeCallLayoutEffectId;
    public final boolean readyToStartCallLayout;
    public final VideoEffectCommunicationSharedEffectInfo sharedEffectInfo;
    public final boolean shouldClearSharedEffectInfo;
    public final Map userIdToActiveEffectStatus;
    public final Map userIdToEffectId;

    public VideoEffectCommunicationEffectMatchMessage(Map map, VideoEffectCommunicationSharedEffectInfo videoEffectCommunicationSharedEffectInfo, long j, boolean z, boolean z2, Map map2) {
        AbstractC165627oS.A1S(Long.valueOf(j), z);
        AbstractC165607oQ.A1W(z2);
        this.userIdToEffectId = map;
        this.sharedEffectInfo = videoEffectCommunicationSharedEffectInfo;
        this.activeCallLayoutEffectId = j;
        this.readyToStartCallLayout = z;
        this.shouldClearSharedEffectInfo = z2;
        this.userIdToActiveEffectStatus = map2;
    }

    public static native VideoEffectCommunicationEffectMatchMessage createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoEffectCommunicationEffectMatchMessage) {
                VideoEffectCommunicationEffectMatchMessage videoEffectCommunicationEffectMatchMessage = (VideoEffectCommunicationEffectMatchMessage) obj;
                Map map = this.userIdToEffectId;
                Map map2 = videoEffectCommunicationEffectMatchMessage.userIdToEffectId;
                if (map != null ? map.equals(map2) : map2 == null) {
                    VideoEffectCommunicationSharedEffectInfo videoEffectCommunicationSharedEffectInfo = this.sharedEffectInfo;
                    VideoEffectCommunicationSharedEffectInfo videoEffectCommunicationSharedEffectInfo2 = videoEffectCommunicationEffectMatchMessage.sharedEffectInfo;
                    if (videoEffectCommunicationSharedEffectInfo == null) {
                        if (videoEffectCommunicationSharedEffectInfo2 != null) {
                            return false;
                        }
                    } else if (videoEffectCommunicationSharedEffectInfo.equals(videoEffectCommunicationSharedEffectInfo2)) {
                    }
                    if (this.activeCallLayoutEffectId == videoEffectCommunicationEffectMatchMessage.activeCallLayoutEffectId && this.readyToStartCallLayout == videoEffectCommunicationEffectMatchMessage.readyToStartCallLayout && this.shouldClearSharedEffectInfo == videoEffectCommunicationEffectMatchMessage.shouldClearSharedEffectInfo) {
                        Map map3 = this.userIdToActiveEffectStatus;
                        Map map4 = videoEffectCommunicationEffectMatchMessage.userIdToActiveEffectStatus;
                        if (map3 == null) {
                            if (map4 != null) {
                                return false;
                            }
                        } else if (map3.equals(map4)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Map map = this.userIdToEffectId;
        int iA01 = (((AnonymousClass002.A01(this.activeCallLayoutEffectId, (((527 + (map == null ? 0 : map.hashCode())) * 31) + AnonymousClass001.A00(this.sharedEffectInfo)) * 31) + (this.readyToStartCallLayout ? 1 : 0)) * 31) + (this.shouldClearSharedEffectInfo ? 1 : 0)) * 31;
        Map map2 = this.userIdToActiveEffectStatus;
        return iA01 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoEffectCommunicationEffectMatchMessage{userIdToEffectId=");
        sbA0k.append(this.userIdToEffectId);
        sbA0k.append(",sharedEffectInfo=");
        sbA0k.append(this.sharedEffectInfo);
        sbA0k.append(",activeCallLayoutEffectId=");
        sbA0k.append(this.activeCallLayoutEffectId);
        sbA0k.append(",readyToStartCallLayout=");
        sbA0k.append(this.readyToStartCallLayout);
        sbA0k.append(",shouldClearSharedEffectInfo=");
        sbA0k.append(this.shouldClearSharedEffectInfo);
        sbA0k.append(",userIdToActiveEffectStatus=");
        return AbstractC165637oT.A0v(this.userIdToActiveEffectStatus, sbA0k);
    }
}
