package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.Callable;

/* renamed from: X.Kay */
/* loaded from: classes8.dex */
public final class CallableC43216Kay implements Callable {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41724JmU A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public CallableC43216Kay(FbUserSession fbUserSession, C41724JmU c41724JmU, String str, String str2, boolean z) {
        this.A02 = str;
        this.A04 = z;
        this.A03 = str2;
        this.A01 = c41724JmU;
        this.A00 = fbUserSession;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A05("count", 10);
        graphQlQueryParamSetA0U.A06("app_id", this.A02);
        graphQlQueryParamSetA0U.A04(AbstractC44809L6o.A00(392), Boolean.valueOf(this.A04));
        graphQlQueryParamSetA0U.A06("context_token_id", this.A03);
        C41724JmU c41724JmU = this.A01;
        graphQlQueryParamSetA0U.A06("funnel_session_key", ((C41717JmN) C273418w.A0D(c41724JmU.A05)).A00());
        graphQlQueryParamSetA0U.A04("add_nt_components", AbstractC22353AkE.A0q(((NPR) C273418w.A0D(c41724JmU.A0B)).A07()));
        graphQlQueryParamSetA0U.A04("add_bloks_arcade", Boolean.valueOf(((NPR) C273418w.A0D(c41724JmU.A0B)).A07()));
        C84783ws c84783ws = new C84783ws(I6T.class, null, "InstantGameArcadeInitialQuery", null, "fbandroid", null, -806720750, 0, 358349073L, 358349073L, false, true);
        AbstractC36441HSw.A0b(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        AbstractC93754aD.A1B(c84793wtA07, false);
        C1OB c1obA02 = C1O9.A02(this.A00);
        AbstractC36438HSt.A1N(c84793wtA07);
        return c1obA02.A03(c84793wtA07);
    }
}
