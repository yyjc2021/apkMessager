package com.facebook.ipc.model;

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
public class FacebookUserCoverPhotoDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FacebookUserCoverPhotoDeserializer() {
        this.A00 = FacebookUserCoverPhoto.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:49:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FacebookUserCoverPhotoDeserializer.class) {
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
                    case -896505829:
                        if (str.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookUserCoverPhoto.class, Property.SYMBOL_Z_ORDER_SOURCE);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -755984436:
                        if (str.equals("offset_x")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookUserCoverPhoto.class, "offsetX");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -755984435:
                        if (str.equals("offset_y")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookUserCoverPhoto.class, "offsetY");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -351768925:
                        if (str.equals("cover_id")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookUserCoverPhoto.class, "coverID");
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
