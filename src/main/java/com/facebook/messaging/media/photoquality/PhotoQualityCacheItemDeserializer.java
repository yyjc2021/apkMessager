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
public class PhotoQualityCacheItemDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PhotoQualityCacheItemDeserializer() {
        this.A00 = PhotoQualityCacheItem.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:49:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PhotoQualityCacheItemDeserializer.class) {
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
                    case -1600030548:
                        if (str.equals("resolution")) {
                            fbJsonFieldA0B = C18Q.A0A(PhotoQualityCacheItem.class, "resolution");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1562254347:
                        if (str.equals("threadKey")) {
                            fbJsonFieldA0B = C18Q.A0A(PhotoQualityCacheItem.class, "threadKey");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -671977800:
                        if (str.equals("thumbnailResolution")) {
                            fbJsonFieldA0B = C18Q.A0A(PhotoQualityCacheItem.class, "thumbnailResolution");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1982469346:
                        if (str.equals("expirationTimeMs")) {
                            fbJsonFieldA0B = C18Q.A0A(PhotoQualityCacheItem.class, "expirationTimeMs");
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
