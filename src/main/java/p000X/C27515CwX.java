package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;

/* renamed from: X.CwX */
/* loaded from: classes6.dex */
public final class C27515CwX {
    public FbUserSession A00;
    public C273418w A01;
    public Set A02;

    public static final void A00(C27515CwX c27515CwX, Boolean bool) {
        for (C26774CjL c26774CjL : c27515CwX.A02) {
            if (C18O.A1Y(bool, false)) {
                c26774CjL.A00.A05(C29798Dyf.A00);
            }
        }
    }

    public final void A01(FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0H(fbUserSession, 1, str);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("page_id", str);
        graphQlQueryParamSetA0U.A06("supply_lever", str2);
        ListenableFuture listenableFutureA05 = AbstractC22353AkE.A0M(fbUserSession).A05(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BAO.class, "OptOutUserToMMMutation", null, null, "fbandroid", 1497302456, 0, 1940010412L, 1940010412L, false, true)), C1081055s.A01);
        C273418w.A0J(this.A01, C28534DcO.A00(this, 11), listenableFutureA05);
    }
}
