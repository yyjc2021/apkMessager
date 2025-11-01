package com.facebook.facedetection.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes10.dex */
public class TagDescriptorDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public TagDescriptorDeserializer() {
        this.A00 = TagDescriptor.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (TagDescriptorDeserializer.class) {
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
                    case -1383228885:
                        if (str.equals("bottom")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_bottom");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -815576439:
                        if (str.equals("target_id")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_targetId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                        if (str.equals("x")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_x");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 121:
                        if (str.equals("y")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_y");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 115029:
                        if (str.equals("top")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_top");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3062416:
                        if (str.equals("crop")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_crop");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3317767:
                        if (str.equals("left")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_left");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 104069929:
                        if (str.equals("model")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_model");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 108511772:
                        if (str.equals("right")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_right");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 109250890:
                        if (str.equals("scale")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_scale");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 829251210:
                        if (str.equals("confidence")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_confidence");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1461133143:
                        if (str.equals("crop_width")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_cropWidth");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1912459702:
                        if (str.equals("crop_height")) {
                            fbJsonFieldA0B = C18Q.A0A(TagDescriptor.class, "_cropHeight");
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
