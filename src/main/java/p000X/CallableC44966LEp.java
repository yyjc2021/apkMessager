package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage;
import java.util.concurrent.Callable;

/* renamed from: X.LEp */
/* loaded from: classes9.dex */
public final class CallableC44966LEp implements Callable {

    /* renamed from: $t */
    public final int f2699$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public CallableC44966LEp(Object obj, Object obj2, String str, int i) {
        this.f2699$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = str;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        C84793wt c84793wtA0F;
        C1OB c1obA02;
        long j;
        String str;
        String str2;
        switch (this.f2699$t) {
            case 0:
                NP9 np9 = (NP9) this.A01;
                C46219Lu4 c46219Lu4 = (C46219Lu4) C273418w.A0D(np9.A0D);
                String str3 = this.A02;
                c46219Lu4.A09(str3);
                ((Callable) this.A00).call();
                ((C46219Lu4) C273418w.A0D(np9.A0D)).A08(str3);
                return C0Es.A00;
            case 1:
                C44965LEo c44965LEo = (C44965LEo) this.A01;
                C273418w.A07(c44965LEo.A01).A00();
                C0M4 c0m4 = c44965LEo.A06.A00;
                if (!((C28601Fl) C273418w.A0D(((C30841Pv) c0m4.get()).A01)).A09()) {
                    return null;
                }
                String str4 = this.A02;
                C30841Pv c30841Pv = (C30841Pv) c0m4.get();
                C1BN.A0G(AbstractC272018e.A05(65552));
                C65592y4 c65592y4A01 = ((C28601Fl) C273418w.A0D(c30841Pv.A01)).A01();
                if (c65592y4A01 == null) {
                    ((C1G6) C273418w.A0D(c44965LEo.A05)).A03();
                    C48c c48cA0A = C273418w.A0A(c44965LEo.A03);
                    C28051Cd c28051Cd = C1QN.A07;
                    C0M4 c0m42 = c44965LEo.A02.A00;
                    C18P.A13(c0m42, c48cA0A, c28051Cd);
                    C30841Pv c30841Pv2 = (C30841Pv) c0m4.get();
                    AbstractC44810L6p.A1I(AbstractC272018e.A05(65552));
                    C65592y4 c65592y4A012 = ((C28601Fl) C273418w.A0D(c30841Pv2.A01)).A01();
                    if (c65592y4A012 != null) {
                        return c65592y4A012;
                    }
                    c65592y4A01 = new C65592y4(C18O.A0e(), C18P.A0F(c0m42), c44965LEo.A00.getPackageName(), str4);
                }
                C30841Pv c30841Pv3 = (C30841Pv) c0m4.get();
                synchronized (c30841Pv3) {
                    ((C28601Fl) C273418w.A0D(c30841Pv3.A01)).A05(c65592y4A01);
                }
                return c65592y4A01;
            case 2:
                InspirationSproutSurfaceDiskStorage.A05((InspirationSproutSurfaceDiskStorage) this.A01, this.A02);
                return null;
            case 3:
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C48215Mw4 c48215Mw4 = ((MUZ) this.A01).A04.A09;
                if (c48215Mw4 == null || (str2 = c48215Mw4.A0f) == null) {
                    str2 = "";
                }
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str2, "game_id");
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, this.A02, "purchase_token");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45883Lln.class, "ConsumePurchase", null, "input", "fbandroid", -219637802, 384, 2268747471L, 2268747471L, false, true));
                C1OB c1obA022 = C1O9.A02((FbUserSession) this.A00);
                AbstractC36438HSt.A1N(c99824lLA02);
                return c1obA022.A04(c99824lLA02);
            case 4:
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C48215Mw4 c48215Mw42 = ((MUZ) this.A01).A04.A09;
                if (c48215Mw42 == null || (str = c48215Mw42.A0f) == null) {
                    str = "";
                }
                graphQlQueryParamSetA0U.A06("game_id", str);
                graphQlQueryParamSetA0U.A06("fb_product_id", this.A02);
                c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C38070I6l.class, null, "InstantGameProductInfoFetchQuery", null, "fbandroid", null, 310124751, 0, 2110726918L, 2110726918L, false, true));
                AbstractC93754aD.A1B(c84793wtA0F, false);
                j = 216762292783668L;
                AbstractC93734aB.A1N(c84793wtA0F, 216762292783668L);
                c1obA02 = C1O9.A02((FbUserSession) this.A00);
                break;
            case 5:
                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U2.A06("game_id", this.A02);
                c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(C45886Llq.class, null, "InstantGameConnectedPlayersQuery", null, "fbandroid", null, -266063672, 0, 3339562641L, 3339562641L, false, true));
                AbstractC93754aD.A1B(c84793wtA0F, false);
                c1obA02 = C1O9.A02((FbUserSession) this.A00);
                j = 216762292783668L;
                break;
            default:
                return null;
        }
        AbstractC93734aB.A1N(c84793wtA0F, j);
        return c1obA02.A06(c84793wtA0F);
    }
}
