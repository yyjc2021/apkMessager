package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.9we */
/* loaded from: classes5.dex */
public final class C209049we {
    public final C273418w A00;
    public final CopyOnWriteArraySet A01;
    public final FbUserSession A02;
    public final Map A03;

    public C209049we(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = AbstractC165607oQ.A0K();
        this.A03 = C18N.A10();
        this.A01 = new CopyOnWriteArraySet();
    }

    public final void A00(Context context, FbUserSession fbUserSession, String str, String str2) {
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("page_id", str);
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C194139Ef.class, null, "GetShouldToggleMMStatusOnOptInHubQuery", null, "fbandroid", null, 1737711968, 0, 286608503L, 286608503L, false, zA0Q)));
        C273418w.A0J(this.A00, new AOI(str2, this, zA0Q ? 1 : 0), settableFutureA0T);
    }
}
