package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.FdT */
/* loaded from: classes7.dex */
public final class C32856FdT {
    public FbUserSession A00;
    public C273418w A01;

    public final void A00(Context context, String str) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("feature_name", str);
        FbUserSession fbUserSession = this.A00;
        graphQlQueryParamSetA0U.A06("page_id", ((FbUserSessionImpl) fbUserSession).A02);
        graphQlQueryParamSetA0U.A06("admin_id", ((FbUserSessionImpl) fbUserSession).A01);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31455Emu.class, null, "BusinessCallingNUXImpressionQuery", null, "fbandroid", null, 2086259244, 0, 474088954L, 474088954L, false, true));
        c84793wtA0F.A00 = C1CL.A02(fbUserSession);
        SettableFuture settableFutureA07 = C1O9.A02(fbUserSession).A07(c84793wtA0F, C273418w.A0E(this.A01));
        C273418w.A0J(this.A01, new H8G(str, context, 1), settableFutureA07);
    }
}
