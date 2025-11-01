package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Throwables;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class StellaMediaItemDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public StellaMediaItemDeserializer() {
        this.A00 = StellaMediaItem.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (StellaMediaItemDeserializer.class) {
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
                            fbJsonFieldA0B = C18Q.A0A(StellaMediaItem.class, Property.ICON_TEXT_FIT_HEIGHT);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -589758114:
                        if (str.equals("mediaDurationMs")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaMediaItem.class, "mediaDurationMs");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -356760352:
                        if (str.equals("thumbnailUri")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaMediaItem.class, "thumbnailUri");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 116076:
                        if (str.equals(TraceFieldType.Uri)) {
                            fbJsonFieldA0B = C18Q.A0A(StellaMediaItem.class, TraceFieldType.Uri);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 113126854:
                        if (str.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                            fbJsonFieldA0B = C18Q.A0A(StellaMediaItem.class, Property.ICON_TEXT_FIT_WIDTH);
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
