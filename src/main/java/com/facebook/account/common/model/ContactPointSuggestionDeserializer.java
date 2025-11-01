package com.facebook.account.common.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class ContactPointSuggestionDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ContactPointSuggestionDeserializer() {
        this.A00 = ContactPointSuggestion.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ContactPointSuggestionDeserializer.class) {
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
                if (iHashCode == -896505829) {
                    if (str.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                        fbJsonFieldA0B = C18Q.A0A(ContactPointSuggestion.class, Property.SYMBOL_Z_ORDER_SOURCE);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 3575610) {
                    if (iHashCode == 111972721 && str.equals("value")) {
                        fbJsonFieldA0B = C18Q.A0A(ContactPointSuggestion.class, "contactPoint");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("type")) {
                        fbJsonFieldA0B = C18Q.A0A(ContactPointSuggestion.class, "contactPointTypeString");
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
