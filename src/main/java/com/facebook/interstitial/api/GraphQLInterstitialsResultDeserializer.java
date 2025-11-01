package com.facebook.interstitial.api;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;
import p000X.ECK;

/* loaded from: classes9.dex */
public class GraphQLInterstitialsResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public GraphQLInterstitialsResultDeserializer() {
        this.A00 = GraphQLInterstitialsResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (GraphQLInterstitialsResultDeserializer.class) {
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
                    case 3492908:
                        if (str.equals("rank")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLInterstitialsResult.class, "rank");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 105190540:
                        if (str.equals("nuxId")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLInterstitialsResult.class, "nuxID");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 111972348:
                        if (str.equals("valid")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLInterstitialsResult.class, "isValid");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 399459178:
                        if (str.equals("maxViews")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLInterstitialsResult.class, "maxViews");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 571038893:
                        if (str.equals("fetchTimeMs")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphQLInterstitialsResult.class, "clientTimeMs");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 985473864:
                        if (str.equals("tree_model")) {
                            fbJsonFieldA0B = ECK.A0K(GraphQLInterstitialsResult.class, "setModel", new Class[]{String.class});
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
