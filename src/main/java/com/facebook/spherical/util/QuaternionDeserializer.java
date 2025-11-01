package com.facebook.spherical.util;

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
public class QuaternionDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public QuaternionDeserializer() {
        this.A00 = Quaternion.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (QuaternionDeserializer.class) {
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
                    case 119:
                        if (str.equals("w")) {
                            fbJsonFieldA0B = C18Q.A0A(Quaternion.class, "w");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                        if (str.equals("x")) {
                            fbJsonFieldA0B = C18Q.A0A(Quaternion.class, "x");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 121:
                        if (str.equals("y")) {
                            fbJsonFieldA0B = C18Q.A0A(Quaternion.class, "y");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 122:
                        if (str.equals("z")) {
                            fbJsonFieldA0B = C18Q.A0A(Quaternion.class, "z");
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
