package com.facebook.video.common.livestreaming.protocol;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.ECJ;

/* loaded from: classes8.dex */
public class VideoBroadcastLiveOnlineEventConfigDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public VideoBroadcastLiveOnlineEventConfigDeserializer() {
        this.A00 = VideoBroadcastLiveOnlineEventConfig.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (VideoBroadcastLiveOnlineEventConfigDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                if (str.hashCode() == 2015319165 && str.equals("creationEntryPoint")) {
                    fbJsonFieldA0B = FbJsonField.jsonField(VideoBroadcastLiveOnlineEventConfig.class.getDeclaredField("creationEntryPoint"), String.class, (AbstractC64452vz) null);
                    A00.put(str, fbJsonFieldA0B);
                } else {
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
