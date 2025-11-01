package com.facebook.account.common.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class ContactPointSuggestionsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ContactPointSuggestionsDeserializer() {
        this.A00 = ContactPointSuggestions.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ContactPointSuggestionsDeserializer.class) {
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
                if (iHashCode != -837947416) {
                    if (iHashCode == -318660954 && str.equals("prefill")) {
                        fbJsonFieldA0B = AbstractC44814L6t.A0E(ContactPointSuggestions.class.getDeclaredField("prefillContactPoints"), ContactPointSuggestion.class);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("autocomplete")) {
                        fbJsonFieldA0B = AbstractC44814L6t.A0E(ContactPointSuggestions.class.getDeclaredField("autocompleteContactPoints"), ContactPointSuggestion.class);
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
