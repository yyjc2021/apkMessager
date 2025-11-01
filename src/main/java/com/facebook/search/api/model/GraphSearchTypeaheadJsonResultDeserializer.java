package com.facebook.search.api.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.google.common.base.Throwables;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class GraphSearchTypeaheadJsonResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public GraphSearchTypeaheadJsonResultDeserializer() {
        this.A00 = GraphSearchTypeaheadJsonResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:172:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (GraphSearchTypeaheadJsonResultDeserializer.class) {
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
                    case -2116042383:
                        if (str.equals("is_prominent")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "isProminent");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1890316748:
                        if (str.equals("is_connected")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "isConnected");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1867586707:
                        if (str.equals("subtext")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "subtext");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1649754289:
                        if (str.equals("suggestion_keys")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1589677104:
                        if (str.equals("keyword_type")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "keywordType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1417004505:
                        if (str.equals("account_claim_status")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "accountClaimStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1385596165:
                        if (str.equals("external_url")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "externalUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1292754926:
                        if (str.equals("bolded_subtext")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "boldedSubtext");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -932608554:
                        if (str.equals("is_badged")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "isBadged");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -896505829:
                        if (str.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, Property.SYMBOL_Z_ORDER_SOURCE);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -740565257:
                        if (str.equals("entity_id")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "entityId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -617021961:
                        if (str.equals("friendship_status")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "friendshipStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -537064932:
                        if (str.equals("result_type")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "resultType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -443729595:
                        if (str.equals("is_scoped")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "isScoped");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -420233987:
                        if (str.equals("work_foreign_entity_type")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "workForeignEntityType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -189781969:
                        if (str.equals("suffix_to_match")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "suffixToMatch");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -126661978:
                        if (str.equals("can_like")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "canLike");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -83937625:
                        if (str.equals("item_logging_id")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "itemLoggingId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 115792:
                        if (str.equals("uid")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "uid");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "name");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3433509:
                        if (str.equals("path")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "path");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3556653:
                        if (str.equals("text")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "text");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3575610:
                        if (str.equals("type")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "link");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 50511102:
                        if (str.equals("category")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "category");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 106642994:
                        if (str.equals("photo")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "photoUri");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 338683180:
                        if (str.equals("category_name")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "categoryName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 381249571:
                        if (str.equals("fragments")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(GraphSearchTypeaheadJsonResult.class.getDeclaredField("fragments"), GraphSearchQueryFragment.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 562983778:
                        if (str.equals("fallback_path")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "fallbackPath");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 626954450:
                        if (str.equals("grammar_type")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "grammarType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 940333882:
                        if (str.equals("item_logging_info")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "itemLoggingInfo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1216835014:
                        if (str.equals("semantic")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "semantic");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1254409948:
                        if (str.equals("structured_info")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "structuredInfo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1280171617:
                        if (str.equals("matched_length")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "matchedLength");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1281211014:
                        if (str.equals("entity_data")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "entityData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1290960689:
                        if (str.equals("keyword_source")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "keywordSource");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1382634407:
                        if (str.equals("all_shared_stories_count")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "allSharedStoriesCount");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1565553213:
                        if (str.equals("is_verified")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "isVerified");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1625464695:
                        if (str.equals("native_android_url")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "nativeAndroidUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1700459158:
                        if (str.equals("verification_status")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "verificationStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1855419682:
                        if (str.equals("is_multi_company_group")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "isMultiCompanyGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1932333101:
                        if (str.equals("creation_time")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "creationTime");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2013390025:
                        if (str.equals("log_info")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "logInfo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2042741313:
                        if (str.equals("grammar_result_set_type")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "grammarResultSetType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2082014945:
                        if (str.equals("is_live")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "isLive");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2145007801:
                        if (str.equals("matched_pos")) {
                            fbJsonFieldA0B = C18Q.A0A(GraphSearchTypeaheadJsonResult.class, "matchedPos");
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
