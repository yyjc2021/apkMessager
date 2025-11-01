package com.facebook.video.fbgrootplayer;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.video.fbgrootplayer.FbGrootDebugDataModel;
import com.google.common.base.Throwables;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;

/* loaded from: classes5.dex */
public class FbGrootDebugDataModel_PlayerEventDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FbGrootDebugDataModel_PlayerEventDeserializer() {
        this.A00 = FbGrootDebugDataModel.PlayerEvent.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0A;
        synchronized (FbGrootDebugDataModel_PlayerEventDeserializer.class) {
            Map map = A00;
            try {
                if (map != null) {
                    fbJsonFieldA0A = (FbJsonField) map.get(str);
                    if (fbJsonFieldA0A == null) {
                    }
                    return fbJsonFieldA0A;
                }
                A00 = AnonymousClass001.A0w();
                switch (str.hashCode()) {
                    case -896505829:
                        if (str.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.PlayerEvent.class, Property.SYMBOL_Z_ORDER_SOURCE);
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -786701938:
                        if (str.equals("payload")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.PlayerEvent.class, "payload");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 55126294:
                        if (str.equals("timestamp")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.PlayerEvent.class, "timestamp");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 96891546:
                        if (str.equals("event")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.PlayerEvent.class, "eventName");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    default:
                        return null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
    }
}
