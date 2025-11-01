package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pando.TreeWithGraphQL;

/* renamed from: X.4lD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99744lD implements InterfaceC50457OTn {
    public C84793wt A00;
    public final GraphQlQueryParamSet A01 = new GraphQlQueryParamSet();

    @Override // p000X.InterfaceC50457OTn
    public /* bridge */ /* synthetic */ InterfaceC89604Fx ACQ() {
        C84793wt c84793wt = this.A00;
        if (c84793wt != null) {
            C18960nH.A0G("AutofillFetchContactDataQueryResponse", AbstractC22351AkC.A00(6));
            return c84793wt;
        }
        C84783ws c84783ws = new C84783ws(C99754lE.class, TreeWithGraphQL.class, "AutofillFetchContactDataQuery", null, "fbpay-android", C99764lF.A00, -181526418, 0, 3666530947L, 3666530947L, false, true);
        c84783ws.A03(this.A01);
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        this.A00 = c84793wtA00;
        return c84793wtA00;
    }
}
