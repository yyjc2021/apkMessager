package com.facebook.video.common.livestreaming.protocol;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class VideoBroadcastLiveTraceConfigDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public VideoBroadcastLiveTraceConfigDeserializer() {
        this.A00 = VideoBroadcastLiveTraceConfig.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (VideoBroadcastLiveTraceConfigDeserializer.class) {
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
                if (iHashCode == -1621206302) {
                    if (str.equals("samplingSource")) {
                        fbJsonFieldA0B = C18Q.A0A(VideoBroadcastLiveTraceConfig.class, "samplingSource");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != -1609594047) {
                    if (iHashCode == 304418251 && str.equals("sampleIntervalInSeconds")) {
                        fbJsonFieldA0B = C18Q.A0A(VideoBroadcastLiveTraceConfig.class, "sampleIntervalInSeconds");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("enabled")) {
                        fbJsonFieldA0B = C18Q.A0A(VideoBroadcastLiveTraceConfig.class, "enabled");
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
