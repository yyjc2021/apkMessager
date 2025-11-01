package p000X;

import android.content.Context;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.HashSet;

/* renamed from: X.CWt */
/* loaded from: classes6.dex */
public final class C26185CWt {
    public Context A00;
    public C273418w A01;
    public HashSet A02;

    public final synchronized void A00(FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        if (str2.length() != 0 && str != null && str.length() != 0) {
            Pair pair = new Pair(str, str2);
            HashSet hashSet = this.A02;
            if (!hashSet.contains(pair)) {
                hashSet.add(pair);
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "page_id");
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str2, "qe_universe");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BLM.class, "FBPagesExposureLoggingMutationMutation", null, "input", "fbandroid", 723331157, 384, 1772292954L, 1772292954L, false, true));
                C1OB c1obA02 = C1O9.A02(fbUserSession);
                AbstractC93734aB.A1N(c99824lLA02, 719088512172496L);
                c1obA02.A04(c99824lLA02);
            }
        }
    }
}
