package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;

/* renamed from: X.CWl */
/* loaded from: classes6.dex */
public final class C26180CWl {
    public FbUserSession A00;
    public C273418w A01;
    public Set A02;

    public final void A00(FbUserSession fbUserSession, String str) {
        boolean zA1Y = AbstractC22357AkI.A1Y(str);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("page_id", str);
        graphQlQueryParamSetA0U.A03("has_acknowledged");
        ListenableFuture listenableFutureA05 = AbstractC22353AkE.A0M(fbUserSession).A05(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BAQ.class, "SetUserAcknowledgedBYOSBannerMutation", null, null, "fbandroid", 1950614997, zA1Y ? 1 : 0, 851944068L, 851944068L, zA1Y, true)), C1081055s.A01);
        C273418w.A0J(this.A01, C28534DcO.A00(this, 12), listenableFutureA05);
    }
}
