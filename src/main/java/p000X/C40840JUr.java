package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.JUr */
/* loaded from: classes8.dex */
public final class C40840JUr {
    public void A00(FbUserSession fbUserSession, InterfaceC44266Ktn interfaceC44266Ktn) {
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("page_id", str);
        C1E6.A0D(new HXI(1, fbUserSession, interfaceC44266Ktn, this), ((C1OB) C1C7.A04(fbUserSession, 16586)).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C38107I7w.class, null, "SuggestedReplyConfigQuery", null, "fbandroid", null, -62794985, 0, 3514009714L, 3514009714L, false, true))));
    }
}
