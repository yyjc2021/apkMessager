package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pando.TreeWithGraphQL;

/* renamed from: X.4km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99474km {
    /* JADX WARN: Type inference failed for: r0v0, types: [X.4kn] */
    public static final C99484kn create() {
        return new InterfaceC50457OTn() { // from class: X.4kn
            public C84793wt A00;
            public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

            @Override // p000X.InterfaceC50457OTn
            public /* bridge */ /* synthetic */ InterfaceC89604Fx ACQ() {
                C84793wt c84793wt = this.A00;
                if (c84793wt != null) {
                    C18960nH.A0G("AutofillFetchContactDataMultipleEntriesQueryResponse", AbstractC22351AkC.A00(6));
                    return c84793wt;
                }
                C84783ws c84783ws = new C84783ws(C99494ko.class, TreeWithGraphQL.class, "AutofillFetchContactDataMultipleEntriesQuery", null, "fbpay-android", C99504kp.A00, 179494178, 0, 1831188709L, 1831188709L, false, true);
                c84783ws.A03(this.A01);
                C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
                this.A00 = c84793wtA00;
                C24750yX.A0F(c84793wtA00);
                return c84793wtA00;
            }
        };
    }
}
