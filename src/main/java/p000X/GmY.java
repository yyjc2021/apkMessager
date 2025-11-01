package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class GmY implements HN2 {
    public Context A00;
    public FbUserSession A01;

    @Override // p000X.HN2
    public void Cke(FbUserSession fbUserSession, C4G6 c4g6, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        if (str2 == null) {
            C18960nH.A0E("MontageGqlReactionHandler", "encodedStoryId is null");
            return;
        }
        Iterator it = c4g6.Bd1().iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            String str3 = (String) C18N.A0o(it);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C24750yX.A0G(str3, 0);
            graphQlQueryParamSetA0U.A06("reaction", str3);
            graphQlQueryParamSetA0U.A06("storyID", str2);
            C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSetA0U, new C84803wu(C31199Eih.class, "StorySendReactionMutation", null, null, "fbandroid", 1589353985, 0, 3485971935L, 3485971935L, false, true));
            Executor executorA18 = ECI.A18();
            C1E6.A0E(new H8A(4), ECI.A0p(C1O9.A02(fbUserSession), c99824lLA00, 1567251216773138L), executorA18);
        }
    }
}
