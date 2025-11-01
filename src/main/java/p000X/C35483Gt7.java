package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.cowatch.intent.model.CowatchShareModel;
import com.facebook.messaging.cowatch.intent.model.CowatchShareSheetOptions;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.CowatchShareIntentModel;
import com.facebook.proxygen.TraceFieldType;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gt7 */
/* loaded from: classes7.dex */
public final class C35483Gt7 implements HPS {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.HPS
    public Class BH7() {
        return CowatchShareIntentModel.class;
    }

    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        HT4 ht4;
        HT4 ht4A0J;
        String strA0n;
        String strA0k;
        String str;
        CowatchShareIntentModel cowatchShareIntentModel = (CowatchShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(cowatchShareIntentModel, 0);
        CowatchShareModel cowatchShareModel = cowatchShareIntentModel.A00;
        CowatchShareSheetOptions cowatchShareSheetOptions = cowatchShareModel.A00;
        if (cowatchShareSheetOptions == null) {
            C273418w.A0G(this.A02);
            String str2 = cowatchShareModel.A03;
            if (str2 == null) {
                throw AnonymousClass001.A0O();
            }
            Exception e = null;
            str = null;
            str = null;
            e = null;
            e = null;
            try {
                FbUserSession fbUserSessionA0A = ECJ.A0A(this.A00);
                C273418w.A0G(this.A01);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06(TraceFieldType.VideoId, str2);
                C1OB c1obA02 = C1O9.A02(fbUserSessionA0A);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30903Eds.class, null, "CoWatchVideoThumbnailQuery", null, "fbandroid", null, 528626428, 0, 79601644L, 79601644L, false, true));
                AbstractC93734aB.A1N(c84793wtA0F, 1055339481777596L);
                GraphQLResult graphQLResult = (GraphQLResult) c1obA02.A03(c84793wtA0F).get();
                if (graphQLResult != null && (ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03) != null && (ht4A0J = C18N.A0J(ht4, C30902Edr.class, 112202875, 983869961)) != null) {
                    HT4 ht4A0J2 = C18N.A0J(ht4A0J, C30900Edp.class, -1639093586, -908151854);
                    if (ht4A0J2 == null || ht4A0J2.A0R(C30899Edo.class, 1039633882) == null) {
                        strA0n = null;
                    } else {
                        HT4 ht4A0Q = ECF.A0Q(ECI.A0I(ht4A0J, C30900Edp.class, -1639093586, -908151854), C30899Edo.class, 1039633882);
                        C24750yX.A0F(ht4A0Q);
                        strA0n = ht4A0Q.A0n();
                    }
                    if (ht4A0J.A0Q(C30901Edq.class, -1625813827) != null) {
                        HT4 ht4A0N = ECF.A0N(ht4A0J, C30901Edq.class, -1625813827);
                        C24750yX.A0F(ht4A0N);
                        strA0k = ht4A0N.A0k();
                    } else {
                        strA0k = null;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                AbstractC19000nL.A04("CowatchSharePreviewLoader", "Failed to execute CoWatch video thumbnail query", e);
            }
            return new C34320GIa(C0RG.A00, e);
        }
        strA0k = cowatchShareSheetOptions.A02;
        str = cowatchShareSheetOptions.A00;
        strA0n = cowatchShareSheetOptions.A01;
        C35450GsU c35450GsU = new C35450GsU();
        c35450GsU.A02 = strA0k;
        c35450GsU.A00 = str;
        c35450GsU.A01 = strA0n;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C34320GIa(c35450GsU);
    }
}
