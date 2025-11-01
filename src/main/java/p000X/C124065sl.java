package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5sl */
/* loaded from: classes4.dex */
public final class C124065sl {
    public static final String A00;

    static {
        Map map = C08O.A03;
        A00 = AbstractC069208n.A01(C124065sl.class);
    }

    public static final void A00(FbUserSession fbUserSession, Function1 function1, long j, boolean z) {
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        C84783ws c84783ws = new C84783ws(C124075sm.class, null, "FetchMontageBadgeSettingQuery", null, "fbandroid", null, -1330286891, 0, 2345690558L, 2345690558L, false, true);
        c84783ws.A00 = graphQlQueryParamSet;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        if (z) {
            ((AbstractC91064Mx) c84793wtA00).A03 = j;
            c84793wtA00.A0F(true);
        }
        if (FbInjector.A02 == null) {
            FbInjector.A00();
        }
        Executor executor = (Executor) C272118f.A01(16437);
        C1E6.A0E(new EG8(function1, 2), C1O9.A02(fbUserSession).A06(c84793wtA00), executor);
    }
}
