package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* renamed from: X.CWa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26174CWa {
    public Context A00;
    public Executor A01;

    public final void A00(FbUserSession fbUserSession, String str, Function0 function0) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("thread_key", str);
        C1E6.A0E(C28534DcO.A00(function0, 47), AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0U, new C84803wu(BGA.class, "HideThreadMutation", null, null, "fbandroid", -1800119804, 0, 3239087955L, 3239087955L, false, true)), this.A01);
    }
}
