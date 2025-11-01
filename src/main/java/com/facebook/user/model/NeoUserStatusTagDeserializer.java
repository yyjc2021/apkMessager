package com.facebook.user.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;

/* loaded from: classes5.dex */
public class NeoUserStatusTagDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public NeoUserStatusTagDeserializer() {
        this.A00 = NeoUserStatusTag.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0A;
        synchronized (NeoUserStatusTagDeserializer.class) {
            Map map = A00;
            try {
                if (map != null) {
                    fbJsonFieldA0A = (FbJsonField) map.get(str);
                    if (fbJsonFieldA0A == null) {
                    }
                    return fbJsonFieldA0A;
                }
                A00 = AnonymousClass001.A0w();
                int iHashCode = str.hashCode();
                if (iHashCode == 3355) {
                    if (str.equals("id")) {
                        fbJsonFieldA0A = C18Q.A0A(NeoUserStatusTag.class, "id");
                        A00.put(str, fbJsonFieldA0A);
                    }
                    return null;
                }
                if (iHashCode == 96632902 && str.equals("emoji")) {
                    fbJsonFieldA0A = C18Q.A0A(NeoUserStatusTag.class, "emoji");
                    A00.put(str, fbJsonFieldA0A);
                }
                return null;
                return fbJsonFieldA0A;
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
    }
}
