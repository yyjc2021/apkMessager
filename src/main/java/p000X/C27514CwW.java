package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;

/* renamed from: X.CwW */
/* loaded from: classes6.dex */
public final class C27514CwW {
    public FbUserSession A00;
    public C273418w A01;
    public Set A02;

    public static final void A00(C27514CwW c27514CwW, Boolean bool) {
        for (C26773CjK c26773CjK : c27514CwW.A02) {
            if (C18O.A1Y(bool, false)) {
                c26773CjK.A00.A05(C29796Dyd.A00);
            }
        }
    }

    public final void A01(FbUserSession fbUserSession, String str) {
        C24750yX.A0H(fbUserSession, 1, str);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("page_id", str);
        graphQlQueryParamSetA0U.A06(AbstractC76793hO.A00(201), "opt_in_hub");
        ListenableFuture listenableFutureA05 = AbstractC22353AkE.A0M(fbUserSession).A05(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BAM.class, "OptInUserToMMMutation", null, null, "fbandroid", -2014528716, 0, 107144967L, 107144967L, false, true)), C1081055s.A01);
        C273418w.A0J(this.A01, C28534DcO.A00(this, 10), listenableFutureA05);
    }
}
