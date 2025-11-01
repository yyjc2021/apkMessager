package com.facebook.growth.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class ContactpointDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ContactpointDeserializer() {
        this.A00 = Contactpoint.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ContactpointDeserializer.class) {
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
                if (iHashCode == -1401557392) {
                    if (str.equals("iso_country_code")) {
                        fbJsonFieldA0B = C18Q.A0A(Contactpoint.class, "isoCountryCode");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 287991977) {
                    if (iHashCode == 1602713016 && str.equals("normalized_contactpoint")) {
                        fbJsonFieldA0B = C18Q.A0A(Contactpoint.class, "normalized");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("contactpoint_type")) {
                        fbJsonFieldA0B = FbJsonField.jsonFieldWithCreator(Contactpoint.class.getDeclaredField("type"));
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
