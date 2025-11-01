package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;

/* renamed from: X.GEm */
/* loaded from: classes7.dex */
public final class C34243GEm {
    public static final void A00(FbUserSession fbUserSession, String str, String str2, String str3, String str4) {
        AbstractC93764aE.A0j(1, str, str2, str3);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "owner_id");
        C06T.A00(c06tA0Q, str2, "muted_user_id");
        C06T.A00(c06tA0Q, str3, "game_id");
        C06T.A00(c06tA0Q, str4, "user_action_type");
        FbInjector.A00();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
        c1obA02.A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30918Ee7.class, "InstantGameCustomUpdateMuteManagementMutation", null, null, "fbandroid", 1375818344, 0, 3755734240L, 3755734240L, false, true)));
    }
}
