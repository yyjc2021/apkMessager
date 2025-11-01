package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public abstract class ED4 {
    public static final void A00(FbUserSession fbUserSession, C45I c45i) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0C(C18P.A0H());
        C271918d c271918dA00 = C271918d.A00(49277);
        C271818c c271818cA00 = C271818c.A00(16437);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C84783ws c84783ws = new C84783ws(C30443ENi.class, null, "FxFbFetaInfoQuery", null, "fbandroid", null, 1691642050, 0, 2816690537L, 2816690537L, false, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        AbstractC93754aD.A1B(c84793wtA00, false);
        AbstractC93734aB.A1N(c84793wtA00, 1085642755668917L);
        ((C5LB) c271918dA00.get()).A05(c45i, C2AA.A02(ECW.A01(ED6.A00, 2), AbstractC93744aC.A0T(fbUserSession, c84793wtA00), (Executor) c271818cA00.get()), "FxFbLinkageCacheGraphQlHelper_FetaInfoQuery", (Executor) c271818cA00.get());
    }
}
