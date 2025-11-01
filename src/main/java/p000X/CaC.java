package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes6.dex */
public abstract class CaC {
    public static final SettableFuture A00(Context context, FbUserSession fbUserSession) {
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        SettableFuture settableFutureA0f = C18N.A0f();
        C1E6.A0D(C28534DcO.A00(settableFutureA0f, 2), AbstractC93744aC.A0T(fbUserSession, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(B86.class, null, "NMEBrandedThreadsConfigInfoQuery", null, "fbandroid", null, -917695948, 0, 2692045359L, 2692045359L, false, zA0Q))));
        return settableFutureA0f;
    }
}
