package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.JcG */
/* loaded from: classes8.dex */
public final class C41107JcG {
    public static SettableFuture A00(FbUserSession fbUserSession, String str) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C24750yX.A0G(str, 0);
        graphQlQueryParamSetA0U.A06("sellerID", str);
        return ((C1OB) C1C7.A04(fbUserSession, 16586)).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C38049I5q.class, null, "InvoicePurchaseProtectionQuery", null, "fbandroid", null, -1451798556, 0, 2218805239L, 2218805239L, false, true)));
    }
}
