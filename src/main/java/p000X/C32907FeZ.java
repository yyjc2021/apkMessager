package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function1;

/* renamed from: X.FeZ */
/* loaded from: classes7.dex */
public final class C32907FeZ {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C8VX A03;

    public final void A00(ThreadKey threadKey, String str, Function1 function1) {
        C8VX c8vx = this.A03;
        c8vx.A02.put(str, C8VY.A04);
        ((C1OF) C273418w.A0D(c8vx.A01)).A09(c8vx.A00, threadKey, "PendingPinMessageV2Cache");
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, C18O.A0g(threadKey), "thread_id");
        C06T.A00(c06tA0Q, str, "message_id");
        C1OB c1obA02 = C1O9.A02(this.A01);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
        ListenableFuture listenableFutureA0p = ECI.A0p(c1obA02, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31260Ejg.class, "MessengerUnpinMessage", null, "input", "fbandroid", 1922237125, 128, 882308925L, 882308925L, false, true)), 415192073395620L);
        C273418w.A0J(this.A02, new C35961H8z(function1, threadKey, this, str, 7), listenableFutureA0p);
    }
}
