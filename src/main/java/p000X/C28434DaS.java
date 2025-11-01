package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.DaS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28434DaS implements InterfaceC30531Og {
    public ListenableFuture A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC90084Ig A05;

    public C28434DaS(Context context, FbUserSession fbUserSession, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0W(context, fbUserSession, interfaceC90084Ig);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A05 = interfaceC90084Ig;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 83249);
        this.A03 = C273318u.A00(83292);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        SettableFuture settableFutureA0T;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
                throw C18P.A0c(str);
            }
            ListenableFuture listenableFuture = this.A00;
            if (listenableFuture != null) {
                listenableFuture.cancel(zA0Q);
                return;
            }
            return;
        }
        OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
        C24750yX.A0G(onThreadVisible, 0);
        if (ThreadKey.A0o(onThreadVisible.A00)) {
            C22462Am2 c22462Am2 = new C22462Am2(this, 9);
            CUM cum = (CUM) C273418w.A0D(this.A04);
            Context context = this.A01;
            if (cum.A03.get()) {
                settableFutureA0T = null;
            } else {
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                FbUserSession fbUserSession = cum.A00;
                graphQlQueryParamSetA0U.A06("user_id", ((FbUserSessionImpl) fbUserSession).A02);
                settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BNB.class, null, "MarketplaceConsumerDisclosureStatusQuery", null, "fbandroid", null, -1124035408, 0, 414215634L, 414215634L, false, zA0Q)));
                C273418w.A0J(cum.A01, new C28520DcA(13, context, cum, c22462Am2), settableFutureA0T);
            }
            this.A00 = settableFutureA0T;
        }
    }
}
