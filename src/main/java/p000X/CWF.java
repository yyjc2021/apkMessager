package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes6.dex */
public final class CWF {
    public FbUserSession A00;

    public final SettableFuture A00(Context context, String str) {
        boolean zA0Q = C24750yX.A0Q(0, context, str);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, AbstractC44809L6o.A00(68));
        FbUserSession fbUserSession = this.A00;
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, ((FbUserSessionImpl) fbUserSession).A00, "actor_id");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
        return AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(BCA.class, "EbNetworkVerificationRestoreSendNotification", null, "data", "fbandroid", 407432901, 384, 2230335674L, 2230335674L, false, zA0Q));
    }
}
