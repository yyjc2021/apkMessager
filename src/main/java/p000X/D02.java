package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes6.dex */
public final class D02 {
    public static final void A00(FbUserSession fbUserSession, EnumC25914CJm enumC25914CJm, Long l, boolean z) {
        C24750yX.A0G(fbUserSession, 4);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        String strValueOf = String.valueOf(l);
        C24750yX.A0G(strValueOf, 0);
        graphQlQueryParamSetA0U.A06("community_id", strValueOf);
        String string = enumC25914CJm.toString();
        C24750yX.A0G(string, 0);
        graphQlQueryParamSetA0U.A06("task_type", string);
        graphQlQueryParamSetA0U.A04("hide_for_everyone", Boolean.valueOf(z));
        C1O9.A02(fbUserSession).A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BAR.class, "CommunityDismissOnboardingTask", null, null, "fbandroid", 1050029034, 0, 294238696L, 294238696L, false, true)));
    }
}
