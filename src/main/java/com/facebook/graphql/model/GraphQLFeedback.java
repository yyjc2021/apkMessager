package com.facebook.graphql.model;

import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.MoreObjects;
import p000X.AnonymousClass001;
import p000X.C4GG;
import p000X.C56521SCc;
import p000X.C56523SCf;
import p000X.C56524SCg;
import p000X.InterfaceC39431ne;
import p000X.PgN;
import p000X.SCO;

/* loaded from: classes11.dex */
public final class GraphQLFeedback extends BaseModelWithTree implements InterfaceC39431ne {
    public GraphQLFeedback(int i, int[] iArr) {
        super(i, iArr);
    }

    @Override // com.facebook.graphql.modelutil.BaseModel, p000X.HTY, com.facebook.graphservice.tree.TreeJNI, com.facebook.graphservice.interfaces.Tree
    public final String getTypeName() {
        return "Feedback";
    }

    @Override // com.facebook.graphql.modelutil.BaseModel, com.facebook.graphservice.tree.TreeJNI
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        BaseModelWithTree baseModelWithTreeA0M = A0M(C56521SCc.class, -238731008, 1104822693);
        if (baseModelWithTreeA0M != null) {
            sbA0k.append("GraphQLTopReactionConnection{edges=[");
            C4GG it = baseModelWithTreeA0M.A0N(96356950, C56521SCc.class, -1691888679).iterator();
            while (it.hasNext()) {
                BaseModelWithTree baseModelWithTree = (BaseModelWithTree) it.next();
                BaseModelWithTree baseModelWithTreeA0M2 = baseModelWithTree.A0M(C56523SCf.class, 3386882, 1717475186);
                if (baseModelWithTreeA0M2 != null) {
                    MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(baseModelWithTree);
                    stringHelper.add("reaction_count", baseModelWithTree.A0F(467831673));
                    stringHelper.add("node.id", baseModelWithTreeA0M2.A0S());
                    stringHelper.add("node.reaction_type", baseModelWithTreeA0M2.A0P(PgN.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1646960752));
                    AnonymousClass001.A1H(sbA0k, stringHelper);
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
            }
            sbA0k.append("]}");
        } else {
            sbA0k.append(StrictModeDI.empty);
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        BaseModelWithTree baseModelWithTreeA0M3 = A0M(C56523SCf.class, -1379139442, -1723273906);
        if (baseModelWithTreeA0M3 != null) {
            sbA0k2.append("GraphQLImportantReactorsConnection{nodes=[");
            C4GG it2 = baseModelWithTreeA0M3.A0N(104993457, C56524SCg.class, 482887193).iterator();
            while (it2.hasNext()) {
                BaseModelWithTree baseModelWithTree2 = (BaseModelWithTree) it2.next();
                MoreObjects.ToStringHelper stringHelper2 = MoreObjects.toStringHelper(baseModelWithTree2);
                stringHelper2.add("node.id", baseModelWithTree2.A0S());
                stringHelper2.add("node.name", baseModelWithTree2.A0R());
                AnonymousClass001.A1H(sbA0k2, stringHelper2);
                sbA0k2.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sbA0k2.append("]}");
        } else {
            sbA0k2.append(StrictModeDI.empty);
        }
        MoreObjects.ToStringHelper stringHelper3 = MoreObjects.toStringHelper(GraphQLFeedback.class);
        stringHelper3.add("id", A0S());
        stringHelper3.add("legacy_api_post_id", A0T(236710015));
        BaseModelWithTree baseModelWithTreeA0M4 = A0M(C56523SCf.class, -1102760936, 329257907);
        if (baseModelWithTreeA0M4 == null) {
            baseModelWithTreeA0M4 = (BaseModelWithTree) SCO.A0Y(null, 329257907).A1S("LikersOfContentConnection", C56523SCf.class, 329257907);
        }
        stringHelper3.add("LikeCount", baseModelWithTreeA0M4.A0F(94851343));
        int iA0F = 0;
        BaseModelWithTree baseModelWithTreeA0M5 = A0M(C56521SCc.class, -1311285127, -1193035112);
        if (baseModelWithTreeA0M5 != null && (iA0F = baseModelWithTreeA0M5.A0F(-407761836)) == 0) {
            iA0F = baseModelWithTreeA0M5.A0F(94851343);
        }
        stringHelper3.add("CommentCount", iA0F);
        stringHelper3.add("doesViewerLike", A0V(1919370462));
        stringHelper3.add("top_reactions", sbA0k.toString());
        stringHelper3.add("important_reactors", sbA0k2.toString());
        return stringHelper3.toString();
    }
}
