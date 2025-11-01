package com.facebook.katana.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class FacebookApiException_ServerExceptionDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FacebookApiException_ServerExceptionDataDeserializer() {
        this.A00 = FacebookApiException$ServerExceptionData.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FacebookApiException_ServerExceptionDataDeserializer.class) {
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
                if (iHashCode == 329868490) {
                    if (str.equals("error_msg")) {
                        fbJsonFieldA0B = C18Q.A0A(FacebookApiException$ServerExceptionData.class, "mErrorMsg");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 1635686852) {
                    if (iHashCode == 1635703681 && str.equals("error_data")) {
                        fbJsonFieldA0B = C18Q.A0A(FacebookApiException$ServerExceptionData.class, "mErrorData");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals(TraceFieldType.ErrorCode)) {
                        fbJsonFieldA0B = C18Q.A0A(FacebookApiException$ServerExceptionData.class, "mErrorCode");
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
