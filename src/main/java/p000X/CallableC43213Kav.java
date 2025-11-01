package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.Callable;

/* renamed from: X.Kav, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class CallableC43213Kav implements Callable {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41724JmU A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public CallableC43213Kav(FbUserSession fbUserSession, C41724JmU c41724JmU, String str, String str2) {
        this.A02 = str;
        this.A03 = str2;
        this.A01 = c41724JmU;
        this.A00 = fbUserSession;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("app_id", this.A02);
        graphQlQueryParamSetA0U.A06("context_token_id", this.A03);
        C41724JmU c41724JmU = this.A01;
        graphQlQueryParamSetA0U.A06("funnel_session_key", ((C41717JmN) C273418w.A0D(c41724JmU.A05)).A00());
        graphQlQueryParamSetA0U.A05("count", 10);
        String str = c41724JmU.A0J;
        if (str != null) {
            graphQlQueryParamSetA0U.A06("cursor", str);
        }
        C84783ws c84783ws = new C84783ws(I6W.class, null, "InstantGameArcadePaginateCardsQuery", null, "fbandroid", null, -2050275653, 0, 1889785610L, 1889785610L, false, true);
        AbstractC36441HSw.A0b(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        AbstractC93754aD.A1B(c84793wtA07, false);
        C1OB c1ob = (C1OB) AbstractC29061Hl.A06(this.A00, 16586);
        AbstractC36438HSt.A1N(c84793wtA07);
        return c1ob.A06(c84793wtA07);
    }
}
