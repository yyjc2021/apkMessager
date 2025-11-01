package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.CWi */
/* loaded from: classes6.dex */
public final class C26179CWi {
    public Context A00;
    public C273418w A01;

    public final void A00(FbUserSession fbUserSession, InterfaceC30092E8e interfaceC30092E8e, ImmutableList immutableList, String str, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (str != null) {
            EZI ezi = new EZI(28);
            ezi.A0A("app_id", str);
            ezi.A0B("grant_permissions", immutableList);
            if (z) {
                ezi.A07("subscribed_to_ig_bot", Boolean.valueOf(z));
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23798BMd.class, "InstantGameGrantPermission", null, "input", "fbandroid", 513080391, 384, 2040767647L, 2040767647L, false, true));
            C1OB c1ob = (C1OB) C1C7.A02(null, fbUserSession, 16586);
            AbstractC93734aB.A1N(c99824lLA02, 216762292783668L);
            ListenableFuture listenableFutureA05 = c1ob.A05(c99824lLA02, C1081055s.A01);
            C273418w.A0J(this.A01, new C28533DcN(interfaceC30092E8e, this, 31), listenableFutureA05);
        }
    }
}
