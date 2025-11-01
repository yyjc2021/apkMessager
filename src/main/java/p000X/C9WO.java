package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.9WO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9WO extends AnonymousClass794 {
    public FbUserSession A00;
    public C273418w A01;
    public ThreadKey A02;
    public ListenableFuture A03;

    @Override // p000X.AnonymousClass794
    public void A0A() {
        FbUserSession fbUserSession = this.A00;
        ThreadKey threadKey = this.A02;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("message_thread_id", C18O.A0g(threadKey));
        SettableFuture settableFutureA06 = ((C1OB) AbstractC29061Hl.A06(fbUserSession, 16586)).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C194719Gl.class, null, "MarketplaceCallingMessageThreadQuery", null, "fbandroid", null, -166361127, 0, 964481870L, 964481870L, false, true)));
        this.A03 = settableFutureA06;
        C273418w.A0J(this.A01, new C90X(threadKey, this, 3), settableFutureA06);
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        ListenableFuture listenableFuture = this.A03;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
        }
        this.A03 = null;
    }
}
