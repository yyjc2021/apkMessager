package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.GIy */
/* loaded from: classes7.dex */
public final class C34342GIy {
    public long A00;
    public C31388Eln A01;
    public FTE A02;
    public final C0M4 A04 = C271918d.A00(68225);
    public final C0M4 A03 = AbstractC93744aC.A0H();
    public final C0M4 A05 = C271918d.A00(16442);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.GIy) */
    public static synchronized ListenableFuture A00(FbUserSession fbUserSession, C34342GIy c34342GIy) {
        ListenableFuture listenableFutureA00;
        synchronized (c34342GIy) {
            if (c34342GIy.A02 != null) {
                c34342GIy.A02 = null;
            }
            listenableFutureA00 = EDO.A00((C48J) c34342GIy.A05.get(), c34342GIy, fbUserSession, 11);
            FTE fte = new FTE();
            fte.A00 = listenableFutureA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c34342GIy.A02 = fte;
        }
        return listenableFutureA00;
    }
}
