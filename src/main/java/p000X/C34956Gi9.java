package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Gi9, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34956Gi9 implements InterfaceC44261Kti {
    public final /* synthetic */ String A00;
    public final /* synthetic */ String A01;

    public C34956Gi9(String str, String str2) {
        this.A01 = str;
        this.A00 = str2;
    }

    @Override // p000X.InterfaceC44261Kti
    public final C84793wt AqW() {
        String str = this.A01;
        String str2 = this.A00;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "thread_fbid");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str2, "query");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "query_params");
        return C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C31664EqR.class, null, "MessageSearchMessagePaginableList", null, "fbandroid", null, -474857485, 0, 3249214447L, 3249214447L, false, true));
    }
}
