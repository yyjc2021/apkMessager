package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.9vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208719vt {
    public final /* synthetic */ C197359Ri A00;

    public C208719vt(C197359Ri c197359Ri) {
        this.A00 = c197359Ri;
    }

    public void A00(String str) {
        C197359Ri c197359Ri = this.A00;
        FbUserSession fbUserSession = c197359Ri.A01;
        Context context = c197359Ri.A00;
        C8II c8ii = (C8II) AbstractC29061Hl.A04(context, fbUserSession, 65974);
        c8ii.A0J.clear();
        c8ii.A0A = true;
        C197359Ri.A00(fbUserSession, c197359Ri);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("app_id", str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9F4.class, null, "CoplaySupportedAppQuery", null, "fbandroid", null, -1112523107, 0, 3714058738L, 3714058738L, false, true));
        c84793wtA0F.A0C(86400L);
        SettableFuture settableFutureA06 = ((C1OB) AbstractC29061Hl.A04(context, fbUserSession, 16586)).A06(c84793wtA0F);
        C273418w.A0J(c197359Ri.A06, new C90X(c8ii, c197359Ri, 6), settableFutureA06);
    }
}
