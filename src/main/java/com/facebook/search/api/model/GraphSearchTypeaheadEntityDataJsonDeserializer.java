package com.facebook.search.api.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class GraphSearchTypeaheadEntityDataJsonDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public GraphSearchTypeaheadEntityDataJsonDeserializer() {
        this.A00 = GraphSearchTypeaheadEntityDataJson.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (GraphSearchTypeaheadEntityDataJsonDeserializer.class) {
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
                    case -1867586707:
                        if (str.equals("subtext")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadEntityDataJson.class, "subtext");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1005738244:
                        if (str.equals("group_join_state")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadEntityDataJson.class, "groupJoinState");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -617021961:
                        if (str.equals("friendship_status")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadEntityDataJson.class, "friendshipStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 115792:
                        if (str.equals("uid")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadEntityDataJson.class, "uid");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadEntityDataJson.class, "name");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3575610:
                        if (str.equals("type")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadEntityDataJson.class, "type");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 50511102:
                        if (str.equals("category")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadEntityDataJson.class, "category");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 178023924:
                        if (str.equals("profile_pic")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadEntityDataJson.class, "profilePic");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1565553213:
                        if (str.equals("is_verified")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadEntityDataJson.class, "isVerified");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1700459158:
                        if (str.equals("verification_status")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadEntityDataJson.class, "verificationStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1919370462:
                        if (str.equals("does_viewer_like")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadEntityDataJson.class, "doesViewerLike");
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
