package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;

/* loaded from: classes7.dex */
public final class GEV {
    public static final void A00(FbUserSession fbUserSession, String str, String str2, String str3) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        Integer numA0r = AbstractC22354AkF.A0r();
        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, numA0r, "token_ent_id");
        C06T.A00(c06tA0Q, numA0r, "thread_key");
        C06T.A00(c06tA0Q, str2, "thread_key_string");
        C06T.A00(c06tA0Q, str, "token_ent_id_string");
        C06T.A00(c06tA0Q, str3, "user_action_type");
        FbInjector.A00();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
        C99824lL c99824lLA0C = ECJ.A0C(graphQlQueryParamSetA0U, new C84803wu(C30846Ecx.class, "NotificationMessagesMutationCall", null, null, "fbandroid", -1915709187, 0, 2721899677L, 2721899677L, false, zA0Q));
        AbstractC93734aB.A1N(c99824lLA0C, 1344955725873500L);
        c1obA02.A04(c99824lLA0C);
    }
}
