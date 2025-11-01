package com.facebook.privacy.audience.uafprivacyoption;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class UAFPrivacyAudienceMemberDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public UAFPrivacyAudienceMemberDeserializer() {
        this.A00 = UAFPrivacyAudienceMember.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (UAFPrivacyAudienceMemberDeserializer.class) {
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
                if (iHashCode == -676507419) {
                    if (str.equals("typeName")) {
                        fbJsonFieldA0B = C18Q.A0A(UAFPrivacyAudienceMember.class, "typeName");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 3355) {
                    if (iHashCode == 3373707 && str.equals("name")) {
                        fbJsonFieldA0B = C18Q.A0A(UAFPrivacyAudienceMember.class, "name");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("id")) {
                        fbJsonFieldA0B = C18Q.A0A(UAFPrivacyAudienceMember.class, "id");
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
