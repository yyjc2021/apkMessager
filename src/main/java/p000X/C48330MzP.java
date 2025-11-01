package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pando.TreeWithGraphQL;
import com.facebookpay.logging.FBPayLoggerData;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.MzP */
/* loaded from: classes9.dex */
public final class C48330MzP {
    public static final long A02 = TimeUnit.DAYS.toSeconds(30);
    public Context A00;
    public InterfaceC50570OZf A01;

    public final C49872O1y A00(C0TY c0ty, FbUserSession fbUserSession, FBPayLoggerData fBPayLoggerData, String str, boolean z) {
        String str2;
        C24750yX.A0G(fbUserSession, 0);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "payment_type");
        C06T.A00(c06tA0Q, C273318u.A05(this.A00, 66270), "actor_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "fixed_client_mutation_id", "client_mutation_id");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C45502Ley.class, TreeWithGraphQL.class, "FBFBPayAuthFlowsContentQuery", null, "fbandroid", C50315OLx.A00, -1752997221, 0, 1687859379L, 1687859379L, false, true));
        C24750yX.A0F(c84793wtA0F);
        long j = A02;
        c84793wtA0F.A0C(j);
        if (z) {
            c84793wtA0F.A0B(j);
            c84793wtA0F.A0A(0);
            str2 = "fetch_auth_flows_cached_content_init";
        } else {
            str2 = "fetch_auth_flows_content_init";
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("logger_data", fBPayLoggerData);
        mapA0w.put("product", str);
        this.A01.Beu(str2, mapA0w);
        return C49872O1y.A00(c0ty, C2AA.A01(O4B.A00, AbstractC93744aC.A0T(fbUserSession, c84793wtA0F)));
    }
}
