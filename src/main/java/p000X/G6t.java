package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class G6t {
    public ListenableFuture A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        SettableFuture settableFutureA0f = C18N.A0f();
        if (!ThreadKey.A0Y(threadKey)) {
            return ECF.A18(AbstractC165617oR.A0j(threadKey));
        }
        AbstractC22359AkK.A0r(fbUserSession).A04(new ECr(settableFutureA0f, 84), Long.parseLong(AbstractC93744aC.A0n(threadKey)));
        return settableFutureA0f;
    }
}
