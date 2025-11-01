package com.facebook.rsys.videoeffectcommunication.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Map;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;

/* loaded from: classes5.dex */
public class VideoEffectCommunicationEffectSyncMessage {
    public final int action;
    public final VideoEffectCommunicationSharedEffectInfo effectInfo;
    public final String senderId;
    public final Map userIdToEffectId;

    public VideoEffectCommunicationEffectSyncMessage(VideoEffectCommunicationSharedEffectInfo videoEffectCommunicationSharedEffectInfo, int i, Map map, String str) {
        AbstractC165627oS.A1Q(videoEffectCommunicationSharedEffectInfo, i);
        this.effectInfo = videoEffectCommunicationSharedEffectInfo;
        this.action = i;
        this.userIdToEffectId = map;
        this.senderId = str;
    }

    public static native VideoEffectCommunicationEffectSyncMessage createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoEffectCommunicationEffectSyncMessage) {
                VideoEffectCommunicationEffectSyncMessage videoEffectCommunicationEffectSyncMessage = (VideoEffectCommunicationEffectSyncMessage) obj;
                if (this.effectInfo.equals(videoEffectCommunicationEffectSyncMessage.effectInfo) && this.action == videoEffectCommunicationEffectSyncMessage.action) {
                    Map map = this.userIdToEffectId;
                    Map map2 = videoEffectCommunicationEffectSyncMessage.userIdToEffectId;
                    if (map != null ? map.equals(map2) : map2 == null) {
                        String str = this.senderId;
                        String str2 = videoEffectCommunicationEffectSyncMessage.senderId;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AnonymousClass002.A03(this.effectInfo, 527) + this.action) * 31;
        Map map = this.userIdToEffectId;
        return ((iA03 + (map == null ? 0 : map.hashCode())) * 31) + AbstractC93734aB.A04(this.senderId);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoEffectCommunicationEffectSyncMessage{effectInfo=");
        sbA0k.append(this.effectInfo);
        sbA0k.append(",action=");
        sbA0k.append(this.action);
        sbA0k.append(",userIdToEffectId=");
        sbA0k.append(this.userIdToEffectId);
        sbA0k.append(",senderId=");
        return AbstractC165647oU.A0b(this.senderId, sbA0k);
    }
}
