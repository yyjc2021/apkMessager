package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class StellaPaginatedContactsResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public StellaPaginatedContactsResultDeserializer() {
        this.A00 = StellaPaginatedContactsResult.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (StellaPaginatedContactsResultDeserializer.class) {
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
                if (iHashCode == -719810848) {
                    if (str.equals("totalPages")) {
                        fbJsonFieldA0B = C18Q.A0A(StellaPaginatedContactsResult.class, "totalPages");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != -567451565) {
                    if (iHashCode == 1144767160 && str.equals("pageNumber")) {
                        fbJsonFieldA0B = C18Q.A0A(StellaPaginatedContactsResult.class, "pageNumber");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("contacts")) {
                        fbJsonFieldA0B = C18Q.A0A(StellaPaginatedContactsResult.class, "contacts");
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
