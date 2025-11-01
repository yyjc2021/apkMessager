package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class G0J {
    public Context A00;
    public C1Ae A01;

    public static final ListenableFuture A00(FbUserSession fbUserSession, Integer num, String str, String str2, long j) {
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, ((FbUserSessionImpl) fbUserSession).A00, "actor_id");
        C06T.A00(c06tA0Q, String.valueOf(j), "thread_fbid");
        C06T.A00(c06tA0Q, str, "user_id");
        C06T.A00(c06tA0Q, str2, "surface");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, num.intValue() != 0 ? "DENY" : "ACCEPT", "response");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        return ECI.A0p(C1O9.A02(fbUserSession), C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C30990EfH.class, "MessengerGroupInviteApprovalMutation", null, "input", "fbandroid", 729670480, 192, 1273529334L, 1273529334L, false, true)), 303646520704038L);
    }
}
