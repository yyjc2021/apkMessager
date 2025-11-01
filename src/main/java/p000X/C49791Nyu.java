package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Nyu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49791Nyu implements InterfaceC50473OUk {
    public final String A00;
    public final boolean A01;
    public final /* synthetic */ C48377N0v A02;

    public C49791Nyu(C48377N0v c48377N0v, String str, boolean z) {
        this.A02 = c48377N0v;
        this.A00 = str;
        this.A01 = z;
    }

    @Override // p000X.InterfaceC50473OUk
    public C2AH AJ9() {
        FbUserSession fbUserSession = C19p.A07;
        C48377N0v c48377N0v = this.A02;
        FbUserSession fbUserSessionA04 = C273418w.A04(c48377N0v.A06);
        String str = this.A00;
        boolean z = this.A01;
        G2m g2m = (G2m) c48377N0v.A00.get();
        C24750yX.A0G(fbUserSessionA04, 0);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("defer_tos_version", "");
        graphQlQueryParamSetA0U.A06("app_name", str);
        graphQlQueryParamSetA0U.A04("add_dma_query", Boolean.valueOf(z));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(Lm0.class, null, "QuicksilverGameInfo", null, "fbandroid", null, -1224243274, 0, 572506448L, 572506448L, false, true));
        C24750yX.A0F(c84793wtA0F);
        G2m.A00(c84793wtA0F, g2m);
        C1OB c1obA02 = C1O9.A02(fbUserSessionA04);
        AbstractC36438HSt.A1N(c84793wtA0F);
        return L7T.A00(c1obA02.A06(c84793wtA0F), c48377N0v, 57);
    }
}
