package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Fe0 */
/* loaded from: classes7.dex */
public final class C32886Fe0 {
    public C0M4 A00;
    public C1Ae A01;
    public C273418w A02;

    public final void A00(FbUserSession fbUserSession, HP9 hp9, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "marketplace_meeting_plan_id");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31081Egk.class, "DeleteMarketplaceMeetingPlanV2Mutation", null, "input", "fbandroid", -70552896, 96, 626503333L, 626503333L, false, true));
        C273418w.A0G(this.A02);
        ListenableFuture listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession), c99824lLA02, 4235075889840483L);
        C1E6.A0C(this.A00, EDM.A00(hp9, 31), listenableFutureA0p);
    }
}
