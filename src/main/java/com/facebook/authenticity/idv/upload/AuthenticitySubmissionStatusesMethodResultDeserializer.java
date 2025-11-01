package com.facebook.authenticity.idv.upload;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class AuthenticitySubmissionStatusesMethodResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public AuthenticitySubmissionStatusesMethodResultDeserializer() {
        this.A00 = AuthenticitySubmissionStatusesMethodResult.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (AuthenticitySubmissionStatusesMethodResultDeserializer.class) {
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
                if (iHashCode != -892481550) {
                    if (iHashCode == 954925063 && str.equals("message")) {
                        fbJsonFieldA0B = C18Q.A0A(AuthenticitySubmissionStatusesMethodResult.class, "message");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("status")) {
                        fbJsonFieldA0B = C18Q.A0A(AuthenticitySubmissionStatusesMethodResult.class, "status");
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
