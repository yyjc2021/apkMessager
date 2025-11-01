package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.HDa */
/* loaded from: classes7.dex */
public final class RunnableC36058HDa implements Runnable {
    public static final String __redex_internal_original_name = "SsoAccountsAsyncFetcher$fetchIGSSOFromAccountSwitcherAsync$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C34681GdZ A01;
    public final /* synthetic */ ED8 A02;

    public RunnableC36058HDa(FbUserSession fbUserSession, C34681GdZ c34681GdZ, ED8 ed8) {
        this.A01 = c34681GdZ;
        this.A00 = fbUserSession;
        this.A02 = ed8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34681GdZ c34681GdZ = this.A01;
        CallerContext callerContext = C34681GdZ.A0G;
        C2AC c2acA00 = ((N24) C273418w.A0D(c34681GdZ.A03)).A00(this.A00);
        C273418w.A0J(c34681GdZ.A04, this.A02, c2acA00);
    }
}
