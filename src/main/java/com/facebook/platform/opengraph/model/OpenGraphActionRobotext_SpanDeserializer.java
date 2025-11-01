package com.facebook.platform.opengraph.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.platform.opengraph.model.OpenGraphActionRobotext;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class OpenGraphActionRobotext_SpanDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public OpenGraphActionRobotext_SpanDeserializer() {
        this.A00 = OpenGraphActionRobotext.Span.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (OpenGraphActionRobotext_SpanDeserializer.class) {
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
                if (iHashCode != -1106363674) {
                    if (iHashCode == -1019779949 && str.equals("offset")) {
                        fbJsonFieldA0B = C18Q.A0A(OpenGraphActionRobotext.Span.class, "start");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("length")) {
                        fbJsonFieldA0B = C18Q.A0A(OpenGraphActionRobotext.Span.class, "length");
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
