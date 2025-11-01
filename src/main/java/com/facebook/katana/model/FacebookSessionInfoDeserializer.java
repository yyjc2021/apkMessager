package com.facebook.katana.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.C39121mv;
import p000X.ECJ;
import p000X.ECK;

/* loaded from: classes9.dex */
public class FacebookSessionInfoDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FacebookSessionInfoDeserializer() {
        this.A00 = FacebookSessionInfo.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:73:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FacebookSessionInfoDeserializer.class) {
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
                    case -1944554010:
                        if (str.equals("session_cookies")) {
                            fbJsonFieldA0B = ECK.A0K(FacebookSessionInfo.class, "setSessionCookies", new Class[]{C39121mv.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1938933922:
                        if (str.equals("access_token")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookSessionInfo.class, "oAuthToken");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1808141293:
                        if (str.equals("machine_id")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookSessionInfo.class, "machineID");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1274492040:
                        if (str.equals("filter")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookSessionInfo.class, "mFilterKey");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -906277200:
                        if (str.equals("secret")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookSessionInfo.class, "sessionSecret");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -309425751:
                        if (str.equals("profile")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookSessionInfo.class, "mMyself");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -265713450:
                        if (str.equals("username")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookSessionInfo.class, "username");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -22145738:
                        if (str.equals("session_key")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookSessionInfo.class, "sessionKey");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 115792:
                        if (str.equals("uid")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookSessionInfo.class, "userId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 817588803:
                        if (str.equals("analytics_claim")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookSessionInfo.class, "analyticsClaim");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1635703681:
                        if (str.equals("error_data")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookSessionInfo.class, "errorData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2044297111:
                        if (str.equals("active_uid")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookSessionInfo.class, "activeUserId");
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
