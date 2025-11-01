package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.FdX */
/* loaded from: classes7.dex */
public final class C32860FdX {
    public Context A00;
    public C1Ae A01;

    public final ListenableFuture A00(FbUserSession fbUserSession, C58472je c58472je, ThreadKey threadKey) {
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, C18O.A0g(threadKey), "thread_fbid");
        c06tA0Q.A0I(c58472je.A03(), "thread_settings");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
        return ECI.A0p(C1O9.A02(fbUserSession), C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30985EfC.class, "ChangeGroupThreadSettings", null, "input", "fbandroid", -364780657, 96, 127757616L, 127757616L, false, true)), 303646520704038L);
    }
}
