package com.facebook.workaccounts.network.errorformat;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class ErrorResponseDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ErrorResponseDeserializer() {
        this.A00 = ErrorResponse.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ErrorResponseDeserializer.class) {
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
                if (iHashCode == -1868084179) {
                    if (str.equals("subcode")) {
                        fbJsonFieldA0B = C18Q.A0A(ErrorResponse.class, "subcode");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 3059181) {
                    if (iHashCode == 954925063 && str.equals("message")) {
                        fbJsonFieldA0B = C18Q.A0A(ErrorResponse.class, "error");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("code")) {
                        fbJsonFieldA0B = C18Q.A0A(ErrorResponse.class, "code");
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
