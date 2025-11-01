package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.G8l */
/* loaded from: classes7.dex */
public final class C34134G8l {
    public final C273418w A00 = AbstractC165607oQ.A0J();

    public final void A00(Context context, FbUserSession fbUserSession, HPZ hpz, String str) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06(TraceFieldType.RequestID, str);
        SettableFuture settableFutureA0h = AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0U, new C84803wu(C31410EmB.class, "TeenModifySettingsCancelRequest", null, null, "fbandroid", -2000375626, 0, 1126633852L, 1126633852L, false, zA0Q));
        C273418w.A0J(this.A00, new H8G(str, hpz, 5), settableFutureA0h);
    }
}
