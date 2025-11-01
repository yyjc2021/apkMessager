package com.facebook.search.api.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class GraphSearchJsonResponseDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public GraphSearchJsonResponseDeserializer() {
        this.A00 = GraphSearchJsonResponse.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (GraphSearchJsonResponseDeserializer.class) {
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
                    case -340323263:
                        if (str.equals("response")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchJsonResponse.class, "response");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -292235662:
                        if (str.equals("query_to_ent_matches")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchJsonResponse.class, "queryToEntsMap");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1788060252:
                        if (str.equals("num_topresults_to_show")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchJsonResponse.class, "numTopResultsToShow");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1903606699:
                        if (str.equals("ids_to_remove_from_cache")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchJsonResponse.class, "cachedIdsToRemove");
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
