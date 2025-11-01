package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.9zX */
/* loaded from: classes5.dex */
public final class C210229zX {
    public static final void A00(FbUserSession fbUserSession, C186298pl c186298pl, Integer num, String str) {
        C24750yX.A0G(num, 0);
        Integer num2 = num.intValue() != 0 ? C0RG.A01 : C0RG.A0C;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, AbstractC93724aA.A00(367));
        C06T.A00(c06tA0Q, String.valueOf(c186298pl.A01), "thread_id");
        C06T.A00(c06tA0Q, 1 - num2.intValue() != 0 ? "IMPRESSION" : "DISMISSAL", "action");
        C06T.A00(c06tA0Q, String.valueOf(c186298pl.A00), "other_user_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
        C1O9.A02(fbUserSession).A06(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9GX.class, "MsgrSafetyInterventionMutation", null, null, "fbandroid", 1274532899, 0, 3595267413L, 3595267413L, false, true)));
    }
}
