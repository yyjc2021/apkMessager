package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.9ul */
/* loaded from: classes5.dex */
public final class C208319ul {
    public final SettableFuture A00(Context context, FbUserSession fbUserSession, InterfaceC22101Afj interfaceC22101Afj, long j) {
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        Executor executorA1F = AbstractC93734aB.A1F(16437);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C24750yX.A0C(c1obA02);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("community_id", String.valueOf(j));
        graphQlQueryParamSetA0U.A06("surface", "THREAD_VIEW");
        SettableFuture settableFutureA06 = c1obA02.A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C194159Eh.class, null, "CommunityCCDeprecationNoticeOnlyQuery", null, "fbandroid", null, 65693584, 0, 2400688223L, 2400688223L, false, zA0Q)));
        C1E6.A0E(new C90X(interfaceC22101Afj, this, zA0Q ? 1 : 0), settableFutureA06, executorA1F);
        C24750yX.A0F(settableFutureA06);
        return settableFutureA06;
    }
}
