package com.facebook.messaging.games.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class InstantGameChannelDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public InstantGameChannelDeserializer() {
        this.A00 = InstantGameChannel.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (InstantGameChannelDeserializer.class) {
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
                if (iHashCode == -1621758706) {
                    if (str.equals("permission_list")) {
                        fbJsonFieldA0B = FbJsonField.jsonField(InstantGameChannel.class.getDeclaredField("permissionList"), String.class, (AbstractC64452vz) null);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != -1287148950) {
                    if (iHashCode == -629092476 && str.equals("privacy_text")) {
                        fbJsonFieldA0B = C18Q.A0A(InstantGameChannel.class, "privacyText");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("application_id")) {
                        fbJsonFieldA0B = C18Q.A0A(InstantGameChannel.class, "applicationId");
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
