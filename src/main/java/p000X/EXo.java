package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class EXo extends C48Q {
    public EXo() {
        super(ECH.A17());
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ C36801iO A02(Object obj) {
        return AbstractC100334mJ.A00();
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ ListenableFuture A04(Object obj) {
        ListenableFuture listenableFutureA00;
        C32962Fg6 c32962Fg6 = (C32962Fg6) obj;
        Preconditions.checkNotNull(c32962Fg6);
        FbUserSession fbUserSession = c32962Fg6.A00;
        C34342GIy c34342GIy = (C34342GIy) C1C7.A04(fbUserSession, 101093);
        synchronized (c34342GIy) {
            FTE fte = c34342GIy.A02;
            listenableFutureA00 = fte == null ? C34342GIy.A00(fbUserSession, c34342GIy) : C1E6.A07(fte.A00);
        }
        return listenableFutureA00;
    }
}
