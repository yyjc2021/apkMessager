package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;

/* renamed from: X.OFi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50174OFi implements Runnable {
    public static final String __redex_internal_original_name = "CaaAccountsHelper$addPreviouslyAuthenticatedAccountsFromBlockStoreWithTimeoutFix$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C22I A01;
    public final /* synthetic */ NNI A02;
    public final /* synthetic */ SettableFuture A03;
    public final /* synthetic */ Collection A04;
    public final /* synthetic */ C0CN A05;

    public RunnableC50174OFi(FbUserSession fbUserSession, C22I c22i, NNI nni, SettableFuture settableFuture, Collection collection, C0CN c0cn) {
        this.A01 = c22i;
        this.A04 = collection;
        this.A05 = c0cn;
        this.A02 = nni;
        this.A03 = settableFuture;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C22I c22i = this.A01;
        Collection collection = this.A04;
        C0CN c0cn = this.A05;
        c22i.A04(new NjR(this.A00, this.A02, this.A03, collection, c0cn, 1));
    }
}
