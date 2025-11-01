package com.facebook.graphql.error;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class GraphQLErrorDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public GraphQLErrorDeserializer() {
        this.A00 = GraphQLError.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (GraphQLErrorDeserializer.class) {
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
                    case -2001855728:
                        if (str.equals(AbstractC93724aA.A00(457))) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "sentryBlockUserInfo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1857640538:
                        if (str.equals("summary")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "summary");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1840544998:
                        if (str.equals("debug_info")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "debugInfo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1724546052:
                        if (str.equals("description")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "description");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1198128887:
                        if (str.equals("api_error_code")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "apiErrorCode");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1090636345:
                        if (str.equals(AbstractC93724aA.A00(15))) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "helpCenterId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -438288118:
                        if (str.equals("is_silent")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "isSilent");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -258359883:
                        if (str.equals("is_transient")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "isTransient");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -168279748:
                        if (str.equals("query_path")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "queryPath");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3059181:
                        if (str.equals("code")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "code");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1028291630:
                        if (str.equals("fb_request_id")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "fbRequestId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1478300413:
                        if (str.equals("severity")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "severity");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1503300620:
                        if (str.equals("requires_reauth")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLError.class, "requiresReauth");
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
