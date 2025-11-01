package com.facebook.search.api.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class SearchTypeaheadJsonResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public SearchTypeaheadJsonResultDeserializer() {
        this.A00 = SearchTypeaheadJsonResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (SearchTypeaheadJsonResultDeserializer.class) {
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
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "subtext");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1417004505:
                        if (str.equals("account_claim_status")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "accountClaimStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -617021961:
                        if (str.equals("friendship_status")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "friendshipStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -420572559:
                        if (str.equals("work_foreign_entity_info")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "workForeignEntityInfo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 115792:
                        if (str.equals("uid")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "uid");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3433509:
                        if (str.equals("path")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "path");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3556653:
                        if (str.equals("text")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "text");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3575610:
                        if (str.equals("type")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "type");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 50511102:
                        if (str.equals("category")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "category");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 106642994:
                        if (str.equals("photo")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "photo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 411587801:
                        if (str.equals("saved_state")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "savedState");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 562983778:
                        if (str.equals("fallback_path")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "fallbackPath");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1518348565:
                        if (str.equals("matched_tokens")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(SearchTypeaheadJsonResult.class.getDeclaredField("matchedTokens"), String.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1565553213:
                        if (str.equals("is_verified")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "isVerified");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1625464695:
                        if (str.equals("native_android_url")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "nativeAndroidUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1700459158:
                        if (str.equals("verification_status")) {
                            fbJsonFieldA0B = C18Q.A0A(SearchTypeaheadJsonResult.class, "verificationStatus");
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
