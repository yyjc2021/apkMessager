package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.ENp */
/* loaded from: classes7.dex */
public final class C30449ENp {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public final void A00(FbUserSession fbUserSession, String str, Function1 function1) {
        C24750yX.A0G(fbUserSession, 0);
        if (str != null) {
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("page_id", str);
            C03G c03g = new C03G();
            C84783ws c84783ws = new C84783ws(C30451ENr.class, null, "MessengerBuyerViewCatalogEntrypointQuery", null, "fbandroid", null, -460485294, 0, 2229494510L, 2229494510L, false, true);
            c84783ws.A00 = graphQlQueryParamSetA0U;
            c03g.element = C84793wt.A00(C84793wt.A00(c84783ws).A0N);
            if (C18N.A1X(C1CO.A08(), 36323161192550372L)) {
                C84793wt c84793wt = (C84793wt) c03g.element;
                ECI.A1J(c84793wt);
                c03g.element = c84793wt;
            }
            C273418w.A07(this.A01).A06(new RunnableC30450ENq(fbUserSession, this, function1, c03g));
        }
    }
}
