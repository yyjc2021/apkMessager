package com.facebook.video.common.livestreaming.protocol;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes10.dex */
public class VideoBroadcastAudioStreamingConfigDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public VideoBroadcastAudioStreamingConfigDeserializer() {
        this.A00 = VideoBroadcastAudioStreamingConfig.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (VideoBroadcastAudioStreamingConfigDeserializer.class) {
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
                    case -2037875358:
                        if (str.equals("useAudioASC")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastAudioStreamingConfig.class, "useAudioASC");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -309425751:
                        if (str.equals("profile")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastAudioStreamingConfig.class, "profile");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -103223411:
                        if (str.equals("bitRate")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastAudioStreamingConfig.class, "bitRate");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 143085994:
                        if (str.equals("sampleRate")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastAudioStreamingConfig.class, "sampleRate");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1432626128:
                        if (str.equals("channels")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastAudioStreamingConfig.class, "channels");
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
