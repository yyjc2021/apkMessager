package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.concurrent.ExecutorService;

/* renamed from: X.85O */
/* loaded from: classes5.dex */
public final class C85O implements CallerContextable {
    public static final String __redex_internal_original_name = "GQLPageContextHelper";
    public final ExecutorService A00;
    public final C85P A01;

    public C85O() {
        C85P c85p = (C85P) AbstractC272018e.A05(98503);
        this.A00 = (ExecutorService) C272118f.A01(16422);
        this.A01 = c85p;
    }

    public static final C2AH A00(FbUserSession fbUserSession, C1OB c1ob, C85O c85o, ThreadSummary threadSummary, String str) {
        C1OB c1ob2 = c1ob;
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A06("page_id", str);
        graphQlQueryParamSet.A00.A03().A0I(GraphQlCallInput.A02.A02(), "processed_message_params");
        C84783ws c84783ws = new C84783ws(C85Q.class, null, "PageContextQuery", null, "fbandroid", null, -1178726155, 0, 2182276671L, 2182276671L, false, true);
        c84783ws.A00 = graphQlQueryParamSet;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        c84793wtA00.A0C(86400L);
        c84793wtA00.A0B(86400L);
        c84793wtA00.A01 = CallerContext.A06(c85o.getClass());
        if (c1ob == null) {
            c1ob2 = (C1OB) C1C7.A02(null, fbUserSession, 16586);
        }
        return C2AA.A02(new C190778yY(c85o, threadSummary, 0), c1ob2.A06(c84793wtA00), c85o.A00);
    }
}
