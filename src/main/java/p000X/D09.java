package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes6.dex */
public abstract class D09 {
    public static final ListenableFuture A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 0);
        boolean zA1Z = AbstractC22357AkI.A1Z(fbUserSession);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, AbstractC22353AkE.A0x(threadKey), "thread_id");
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BB7.class, "ResetChannelInviteLinkMutation", null, "data", "fbandroid", -488025089, 192, 2835370098L, 2835370098L, false, zA1Z));
        AbstractC93734aB.A1N(c99824lLA02, 951388345621219L);
        return c1obA02.A05(c99824lLA02, C1081055s.A01);
    }

    public static final ListenableFuture A01(Context context, FbUserSession fbUserSession, String str) {
        C24750yX.A0G(context, 0);
        boolean zA1Z = AbstractC22357AkI.A1Z(fbUserSession);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "community_id");
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BBB.class, "ResetCommunityInviteLinkMutation", null, "data", "fbandroid", 1775827671, 192, 3255956732L, 3255956732L, false, zA1Z));
        AbstractC93734aB.A1N(c99824lLA02, 951388345621219L);
        return c1obA02.A05(c99824lLA02, C1081055s.A01);
    }
}
