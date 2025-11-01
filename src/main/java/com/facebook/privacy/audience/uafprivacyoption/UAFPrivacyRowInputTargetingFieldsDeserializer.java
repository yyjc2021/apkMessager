package com.facebook.privacy.audience.uafprivacyoption;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes8.dex */
public class UAFPrivacyRowInputTargetingFieldsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public UAFPrivacyRowInputTargetingFieldsDeserializer() {
        this.A00 = UAFPrivacyRowInputTargetingFields.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (UAFPrivacyRowInputTargetingFieldsDeserializer.class) {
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
                if (iHashCode != 283604764) {
                    if (iHashCode == 2031857406 && str.equals("targetedPublishingId")) {
                        fbJsonFieldA0B = C18Q.A0A(UAFPrivacyRowInputTargetingFields.class, "targetedPublishingId");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("targetedPublishingFields")) {
                        fbJsonFieldA0B = C18Q.A0A(UAFPrivacyRowInputTargetingFields.class, "targetedPublishingFields");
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
