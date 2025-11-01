package com.facebook.presence.requeststream;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;
import p000X.FTZ;

/* loaded from: classes7.dex */
public class PresenceAmendmentAdditionalContactsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PresenceAmendmentAdditionalContactsDeserializer() {
        this.A00 = PresenceAmendmentAdditionalContacts.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PresenceAmendmentAdditionalContactsDeserializer.class) {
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
                if (iHashCode == 3552645) {
                    if (str.equals("task")) {
                        fbJsonFieldA0B = C18Q.A0A(FTZ.class, "task");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 693933066) {
                    if (iHashCode == 1893574042 && str.equals("additionalContacts")) {
                        fbJsonFieldA0B = FbJsonField.jsonField(PresenceAmendmentAdditionalContacts.class.getDeclaredField("additionalContacts"), String.class, (AbstractC64452vz) null);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("requestId")) {
                        fbJsonFieldA0B = C18Q.A0A(PresenceAmendmentAdditionalContacts.class, "requestId");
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
