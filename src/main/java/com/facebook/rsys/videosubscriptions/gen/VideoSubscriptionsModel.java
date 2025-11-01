package com.facebook.rsys.videosubscriptions.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class VideoSubscriptionsModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(90);
    public static long sMcfTypeId;
    public final Map renderSubscriptionsMap;
    public final Map streamIdToQuality;
    public final VideoSubscriptions videoSubscriptions;

    public class Builder {
        public Map renderSubscriptionsMap;
        public Map streamIdToQuality;
        public VideoSubscriptions videoSubscriptions;

        public VideoSubscriptionsModel build() {
            return new VideoSubscriptionsModel(this);
        }
    }

    public VideoSubscriptionsModel(Builder builder) {
        C1RM.A00(builder.videoSubscriptions);
        C1RM.A00(builder.renderSubscriptionsMap);
        C1RM.A00(builder.streamIdToQuality);
        this.videoSubscriptions = builder.videoSubscriptions;
        this.renderSubscriptionsMap = builder.renderSubscriptionsMap;
        this.streamIdToQuality = builder.streamIdToQuality;
    }

    public static native VideoSubscriptionsModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoSubscriptionsModel) {
                VideoSubscriptionsModel videoSubscriptionsModel = (VideoSubscriptionsModel) obj;
                if (!this.videoSubscriptions.equals(videoSubscriptionsModel.videoSubscriptions) || !this.renderSubscriptionsMap.equals(videoSubscriptionsModel.renderSubscriptionsMap) || !this.streamIdToQuality.equals(videoSubscriptionsModel.streamIdToQuality)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.videoSubscriptions, 527) + this.renderSubscriptionsMap.hashCode()) * 31) + this.streamIdToQuality.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoSubscriptionsModel{videoSubscriptions=");
        sbA0k.append(this.videoSubscriptions);
        sbA0k.append(",renderSubscriptionsMap=");
        sbA0k.append(this.renderSubscriptionsMap);
        sbA0k.append(",streamIdToQuality=");
        return AbstractC165637oT.A0v(this.streamIdToQuality, sbA0k);
    }
}
