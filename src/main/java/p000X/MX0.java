package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class MX0 {
    public Context A00;
    public C273418w A01;

    public final void A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        if (str == null || str.length() == 0) {
            return;
        }
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "game_id");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45768Ljn.class, "InstantGameShortcutPromptPresentedMutation", null, "input", "fbandroid", 1695544783, 128, 1386792845L, 1386792845L, false, true));
        C1OB c1ob = (C1OB) AbstractC29061Hl.A04(this.A00, fbUserSession, 16586);
        AbstractC36438HSt.A1N(c99824lLA02);
        ListenableFuture listenableFutureA04 = c1ob.A04(c99824lLA02);
        C273418w.A0J(this.A01, new O4Y(7), listenableFutureA04);
    }
}
