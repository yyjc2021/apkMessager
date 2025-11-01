package com.facebook.rsys.videosubscriptions.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Map;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class VideoSubscriptions {
    public static InterfaceC881448s CONVERTER = new C187028r1(89);
    public static long sMcfTypeId;
    public final boolean dominantIncludeSelf;
    public final int dominantStreamQuality;
    public final Map subscriptionsMap;
    public final int videoSubscriptionsMode;

    public class Builder {
        public boolean dominantIncludeSelf;
        public int dominantStreamQuality;
        public Map subscriptionsMap;
        public int videoSubscriptionsMode;

        public VideoSubscriptions build() {
            return new VideoSubscriptions(this);
        }
    }

    public VideoSubscriptions(Builder builder) {
        boolean z;
        int i = builder.videoSubscriptionsMode;
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null) {
            C1RM.A00(objValueOf);
        } else {
            Map map = builder.subscriptionsMap;
            if (map != null) {
                int i2 = builder.dominantStreamQuality;
                objValueOf = Integer.valueOf(i2);
                if (objValueOf != null && (objValueOf = Boolean.valueOf((z = builder.dominantIncludeSelf))) != null) {
                    this.videoSubscriptionsMode = i;
                    this.subscriptionsMap = map;
                    this.dominantStreamQuality = i2;
                    this.dominantIncludeSelf = z;
                    return;
                }
                C1RM.A00(objValueOf);
            } else {
                C1RM.A00(map);
            }
        }
        throw C0RU.createAndThrow();
    }

    public VideoSubscriptions(Map map, int i, boolean z) {
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null || (objValueOf = Boolean.valueOf(z)) == null) {
            C1RM.A00(objValueOf);
            throw C0RU.createAndThrow();
        }
        this.videoSubscriptionsMode = 2;
        this.subscriptionsMap = map;
        this.dominantStreamQuality = i;
        this.dominantIncludeSelf = z;
    }

    public static native VideoSubscriptions createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoSubscriptions) {
                VideoSubscriptions videoSubscriptions = (VideoSubscriptions) obj;
                if (this.videoSubscriptionsMode != videoSubscriptions.videoSubscriptionsMode || !this.subscriptionsMap.equals(videoSubscriptions.subscriptionsMap) || this.dominantStreamQuality != videoSubscriptions.dominantStreamQuality || this.dominantIncludeSelf != videoSubscriptions.dominantIncludeSelf) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((527 + this.videoSubscriptionsMode) * 31) + this.subscriptionsMap.hashCode()) * 31) + this.dominantStreamQuality) * 31) + (this.dominantIncludeSelf ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoSubscriptions{videoSubscriptionsMode=");
        sbA0k.append(this.videoSubscriptionsMode);
        sbA0k.append(",subscriptionsMap=");
        sbA0k.append(this.subscriptionsMap);
        sbA0k.append(",dominantStreamQuality=");
        sbA0k.append(this.dominantStreamQuality);
        sbA0k.append(",dominantIncludeSelf=");
        return AbstractC165647oU.A0c(sbA0k, this.dominantIncludeSelf);
    }
}
