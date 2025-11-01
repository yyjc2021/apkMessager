package com.facebook.photos.creativeediting.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class StickerParamsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public StickerParamsDeserializer() {
        this.A00 = StickerParams.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:64:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (StickerParamsDeserializer.class) {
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
                    case -1351318280:
                        if (str.equals("isFlipped")) {
                            fbJsonFieldA0B = C18Q.A0A(StickerParams.class, "isFlipped");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -294460212:
                        if (str.equals("uniqueId")) {
                            fbJsonFieldA0B = C18Q.A0A(StickerParams.class, "uniqueId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (str.equals("id")) {
                            fbJsonFieldA0B = C18Q.A0A(StickerParams.class, "id");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 467837203:
                        if (str.equals("frameCreditText")) {
                            fbJsonFieldA0B = C18Q.A0A(StickerParams.class, "frameCreditText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 515696928:
                        if (str.equals("isSelectable")) {
                            fbJsonFieldA0B = C18Q.A0A(StickerParams.class, "isSelectable");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1257558860:
                        if (str.equals("relative_image_overlay_params")) {
                            fbJsonFieldA0B = C18Q.A0A(StickerParams.class, "overlayParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1596728855:
                        if (str.equals("stickerType")) {
                            fbJsonFieldA0B = C18Q.A0A(StickerParams.class, "stickerType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1723227158:
                        if (str.equals("isFrameItem")) {
                            fbJsonFieldA0B = C18Q.A0A(StickerParams.class, "isFrameItem");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2009526700:
                        if (str.equals("force_static_burn")) {
                            fbJsonFieldA0B = C18Q.A0A(StickerParams.class, "forceStaticBurn");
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
