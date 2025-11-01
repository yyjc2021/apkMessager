package com.facebook.auth.credentials;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class DBLLocalAuthCredentialsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public DBLLocalAuthCredentialsDeserializer() {
        this.A00 = DBLLocalAuthCredentials.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:64:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (DBLLocalAuthCredentialsDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -2099335069:
                        if (str.equals("session_cookie_string")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLLocalAuthCredentials.class, "sessionCookieString");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1938933922:
                        if (str.equals("access_token")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLLocalAuthCredentials.class, "accessToken");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1808141293:
                        if (str.equals("machine_id")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLLocalAuthCredentials.class, "machineId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -906277200:
                        if (str.equals("secret")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLLocalAuthCredentials.class, "secret");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -265713450:
                        if (str.equals("username")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLLocalAuthCredentials.class, "username");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -22145738:
                        if (str.equals("session_key")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLLocalAuthCredentials.class, "sessionKey");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 115792:
                        if (str.equals("uid")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLLocalAuthCredentials.class, "uid");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 817588803:
                        if (str.equals("analytics_claim")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLLocalAuthCredentials.class, "analyticsClaim");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 931662652:
                        if (str.equals("confirmation_status")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLLocalAuthCredentials.class, "confirmationStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
