package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pando.TreeWithGraphQL;

/* renamed from: X.5US, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5US {
    /* JADX WARN: Type inference failed for: r0v0, types: [X.5UT] */
    public static final C5UT create() {
        return new InterfaceC50457OTn() { // from class: X.5UT
            public C84793wt A00;
            public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

            @Override // p000X.InterfaceC50457OTn
            public /* bridge */ /* synthetic */ InterfaceC89604Fx ACQ() {
                C84793wt c84793wt = this.A00;
                if (c84793wt != null) {
                    C18960nH.A0G("AutofillFetchSettingsQueryResponse", AbstractC22351AkC.A00(6));
                    return c84793wt;
                }
                C84783ws c84783ws = new C84783ws(C5UU.class, TreeWithGraphQL.class, "AutofillFetchSettingsQuery", null, "fbpay-android", C5UV.A00, -1231811213, 0, 1423841161L, 1423841161L, false, true);
                c84783ws.A03(this.A01);
                C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
                this.A00 = c84793wtA00;
                C24750yX.A0F(c84793wtA00);
                return c84793wtA00;
            }
        };
    }
}
