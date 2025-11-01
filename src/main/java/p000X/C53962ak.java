package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.2ak */
/* loaded from: classes2.dex */
public final class C53962ak implements CallerContextable {
    public static final String __redex_internal_original_name = "MessengerProfileImageFetcher";
    public C2EG A00;
    public final C273418w A08 = C273518x.A00(16397);
    public final C273418w A06 = C273518x.A00(32785);
    public final C273418w A07 = C273518x.A00(32795);
    public final C273418w A05 = C273518x.A00(32786);
    public final C273418w A02 = C273518x.A00(32822);
    public final C273418w A03 = C273518x.A00(67031);
    public final C273418w A04 = C273518x.A00(67028);
    public final C273418w A01 = C273318u.A00(65947);

    public synchronized C4AG A00(FbUserSession fbUserSession, CallerContext callerContext, C2CD c2cd, UserKey userKey) {
        boolean z;
        C4AG c4agA09;
        C24750yX.A0G(fbUserSession, 3);
        C29321Iv c29321Iv = (C29321Iv) this.A03.A00.get();
        synchronized (c29321Iv.A09) {
            z = c29321Iv.A02.indexOfKey(5505027) >= 0;
        }
        if (z) {
            ListenableFuture listenableFutureSubmit = ((AnonymousClass469) this.A08.A00.get()).submit(new CallableC62372s7(fbUserSession, callerContext, c2cd, this, userKey, 1));
            C53972al c53972al = new C53972al();
            c53972al.A01 = listenableFutureSubmit;
            C1E6.A0E(new C62922t0(c53972al, 3), listenableFutureSubmit, C1E5.A01);
            c4agA09 = c53972al;
        } else {
            c4agA09 = ((C2DT) this.A06.A00.get()).A09(c2cd, callerContext);
        }
        return c4agA09;
    }
}
