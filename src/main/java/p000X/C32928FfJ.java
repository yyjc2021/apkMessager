package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.FfJ */
/* loaded from: classes7.dex */
public final class C32928FfJ {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public final void A00(FbUserSession fbUserSession, boolean z) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A04("input", Boolean.valueOf(z));
        ListenableFuture listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession), C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31097Eh0.class, "NewFriendBumpNotificationSettingMutation", null, null, "fbandroid", 1214431447, 0, 2904971089L, 2904971089L, false, true)), 301578351120862L);
        C273418w.A0J(this.A05, ED8.A00(this, fbUserSession, 33), listenableFutureA0p);
    }
}
