package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.N1l */
/* loaded from: classes9.dex */
public final class C48382N1l {
    public final C0M4 A00 = C271818c.A00(16424);
    public final C0M4 A01 = AbstractC44814L6t.A0G();

    public void A00(FbUserSession fbUserSession, OWw oWw, N36 n36, String str) {
        String str2 = n36.A00;
        MJ1 mj1A00 = n36.A00();
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA02 = null;
        C06T c06tA022 = null;
        int iOrdinal = mj1A00.ordinal();
        if (iOrdinal == 7) {
            c06tA022 = anonymousClass067.A02();
            C06T.A00(c06tA022, str2, "thread_id");
        } else if (iOrdinal == 2) {
            c06tA022 = anonymousClass067.A02();
            C06T.A00(c06tA022, str2, "group_id");
        } else if (iOrdinal == 6) {
            c06tA022 = anonymousClass067.A02();
            C06T.A00(c06tA022, str2, "story_token");
        } else if (iOrdinal == 3) {
            c06tA022 = anonymousClass067.A02();
            C06T.A00(c06tA022, str2, "link_fragment");
        }
        if (str2 != null) {
            c06tA02 = anonymousClass067.A02();
            C06T.A00(c06tA02, str2, "context_source_id");
        }
        if (c06tA02 == null) {
            c06tA02 = anonymousClass067.A02();
        }
        if (c06tA022 == null) {
            c06tA022 = anonymousClass067.A02();
        }
        c06tA02.A0I(c06tA022, "key");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "app_id");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C45807LkV.class, null, "QuicksilverSdkContextInfoQuery", null, "fbandroid", null, -667408802, 0, 4091794597L, 4091794597L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C1OB c1ob = (C1OB) C1C7.A04(fbUserSession, 16586);
        AbstractC36438HSt.A1N(c84793wtA0F);
        ECF.A0M(this.A00).A06(new OE0(new C45184LWe(oWw, this, 13), this, c1ob.A06(c84793wtA0F)));
    }

    public void A01(FbUserSession fbUserSession, OWw oWw, String str) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("contextTokenId", str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(Lk2.class, null, "QuicksilverContextInfoQuery", null, "fbandroid", null, -260727070, 0, 1857654831L, 1857654831L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C1OB c1ob = (C1OB) C1C7.A04(fbUserSession, 16586);
        AbstractC36438HSt.A1N(c84793wtA0F);
        SettableFuture settableFutureA06 = c1ob.A06(c84793wtA0F);
        ECF.A0M(this.A00).A06(new OE0(new C45184LWe(oWw, this, 12), this, settableFutureA06));
    }
}
