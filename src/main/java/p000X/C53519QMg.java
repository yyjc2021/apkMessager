package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.QMg */
/* loaded from: classes10.dex */
public final class C53519QMg {
    public final C48J A00 = (C48J) AbstractC272018e.A05(16442);

    public final synchronized ListenableFuture A00(FbUserSession fbUserSession, QL5 ql5) {
        ListenableFuture listenableFutureSubmit;
        C24750yX.A0G(fbUserSession, 0);
        listenableFutureSubmit = this.A00.submit(new CallableC51116OkM(ql5, fbUserSession, 15));
        C24750yX.A0C(listenableFutureSubmit);
        return listenableFutureSubmit;
    }
}
