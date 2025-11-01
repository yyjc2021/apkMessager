package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.8Pv */
/* loaded from: classes5.dex */
public final class C176938Pv {
    public ListenableFuture A00(FbUserSession fbUserSession, long j) {
        SettableFuture settableFuture = new SettableFuture();
        if (j != -1) {
            ((C112715Pz) C1C7.A02(null, fbUserSession, 66406)).A05(new C187358rd(settableFuture, 20), j);
            return settableFuture;
        }
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0C(listenableFuture);
        return listenableFuture;
    }
}
