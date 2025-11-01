package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class G9a {
    public final C273418w A01 = AbstractC22354AkF.A0A();
    public IFA A00 = new IFA("", false, false, false, false);

    public final SettableFuture A00(Context context, FbUserSession fbUserSession, Runnable runnable) {
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31125EhT.class, null, "FetchMontageShareSettings", null, "fbandroid", null, -113611803, 0, 3113953736L, 3113953736L, false, C24750yX.A0Q(0, context, fbUserSession)));
        c84793wtA0F.A0B(C18N.A0B(C1CO.A03(), 72623258410943821L));
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
        C273418w.A0J(this.A01, ED8.A00(this, runnable, 44), settableFutureA0T);
        C24750yX.A0F(settableFutureA0T);
        return settableFutureA0T;
    }
}
