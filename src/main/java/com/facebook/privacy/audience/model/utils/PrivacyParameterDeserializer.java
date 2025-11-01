package com.facebook.privacy.audience.model.utils;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class PrivacyParameterDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PrivacyParameterDeserializer() {
        this.A00 = PrivacyParameter.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PrivacyParameterDeserializer.class) {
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
                    case -600094315:
                        if (str.equals("friends")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyParameter.class, "friends");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3079692:
                        if (str.equals("deny")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyParameter.class, "deny");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 92906313:
                        if (str.equals("allow")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyParameter.class, "allow");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 111972721:
                        if (str.equals("value")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyParameter.class, "value");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1434631203:
                        if (str.equals("settings")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyParameter.class, "settings");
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
