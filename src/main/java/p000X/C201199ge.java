package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.9ge */
/* loaded from: classes5.dex */
public final class C201199ge {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public final ListenableFuture A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, threadSummary);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("other_user_id", AbstractC93734aB.A15(threadSummary.A0i));
        return C1O9.A02(fbUserSession).A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9FQ.class, "ProactiveWarningDismissTimestampMutation", null, null, "fbandroid", -1124545263, 0, 4125584088L, 4125584088L, false, zA0Q)));
    }
}
