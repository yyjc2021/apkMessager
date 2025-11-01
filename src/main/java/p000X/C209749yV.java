package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.9yV */
/* loaded from: classes5.dex */
public final class C209749yV {
    public static final void A00(FbUserSession fbUserSession, String str, long j) {
        C24750yX.A0J(str, fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("community_id", String.valueOf(j));
        graphQlQueryParamSetA0U.A06("surface", str);
        C1O9.A02(fbUserSession).A06(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C194169Ei.class, "CommunityDeprecationNoticeDismissTask", null, null, "fbandroid", 899515435, 0, 544283387L, 544283387L, false, true)));
    }
}
