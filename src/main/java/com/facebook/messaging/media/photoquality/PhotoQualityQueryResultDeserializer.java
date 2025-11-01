package com.facebook.messaging.media.photoquality;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class PhotoQualityQueryResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PhotoQualityQueryResultDeserializer() {
        this.A00 = PhotoQualityQueryResult.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PhotoQualityQueryResultDeserializer.class) {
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
                if (iHashCode != -1600030548) {
                    if (iHashCode == 820244959 && str.equals("thumbnail_resolution")) {
                        fbJsonFieldA0B = C18Q.A0A(PhotoQualityQueryResult.class, "thumbnailResolution");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("resolution")) {
                        fbJsonFieldA0B = C18Q.A0A(PhotoQualityQueryResult.class, "resolution");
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
