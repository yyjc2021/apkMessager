package com.facebook.video.common.livestreaming.protocol;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class VideoBroadcastLiveWithConfigDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public VideoBroadcastLiveWithConfigDeserializer() {
        this.A00 = VideoBroadcastLiveWithConfig.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (VideoBroadcastLiveWithConfigDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode == 540947080) {
                    if (str.equals("isUseRtmpDimensionsForLiveswapEnabled")) {
                        fbJsonFieldA0B = C18Q.A0A(VideoBroadcastLiveWithConfig.class, "isUseRtmpDimensionsForLiveSwapEnabled");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 1137806104) {
                    if (iHashCode == 1328403556 && str.equals("isCenterCropOutputFrameEnabled")) {
                        fbJsonFieldA0B = C18Q.A0A(VideoBroadcastLiveWithConfig.class, "isCenterCropOutputFrameEnabled");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("isMuteModerationEnabled")) {
                        fbJsonFieldA0B = C18Q.A0A(VideoBroadcastLiveWithConfig.class, "isMuteModerationEnabled");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
