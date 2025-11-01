package com.facebook.video.common.livestreaming.protocol;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes10.dex */
public class VideoBroadcastVideoStreamingConfigDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public VideoBroadcastVideoStreamingConfigDeserializer() {
        this.A00 = VideoBroadcastVideoStreamingConfig.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (VideoBroadcastVideoStreamingConfigDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -1221029593:
                        if (str.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastVideoStreamingConfig.class, Property.ICON_TEXT_FIT_HEIGHT);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -456581970:
                        if (str.equals("videoProfile")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastVideoStreamingConfig.class, "videoProfile");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -103223411:
                        if (str.equals("bitRate")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastVideoStreamingConfig.class, "bitRate");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 113126854:
                        if (str.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastVideoStreamingConfig.class, Property.ICON_TEXT_FIT_WIDTH);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 545057773:
                        if (str.equals("frameRate")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastVideoStreamingConfig.class, "frameRate");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1538135913:
                        if (str.equals("iFrameInterval")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastVideoStreamingConfig.class, "iFrameInterval");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
