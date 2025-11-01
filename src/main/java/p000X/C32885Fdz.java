package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Fdz */
/* loaded from: classes7.dex */
public final class C32885Fdz {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final C4H6 A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        if (context == null || threadKey == null) {
            return AbstractC165617oR.A0h(AnonymousClass001.A0L(AbstractC22351AkC.A00(270)));
        }
        boolean zA1V = C18N.A1V(C1DO.A0A, C1CO.A08(), 36311105222544133L);
        SettableFuture settableFutureA0f = C18N.A0f();
        C35958H8w c35958H8w = new C35958H8w(2, this, settableFutureA0f, zA1V);
        C64352vo c64352voA00 = C64352vo.A00(53);
        long jA0w = threadKey.A0w();
        c64352voA00.A0A(String.valueOf(jA0w), "message_thread_id");
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        C95214d3 c95214d3 = (C95214d3) C273418w.A0D(this.A02);
        String strA0W = AbstractC10760Rg.A0W(AbstractC93724aA.A00(475), jA0w);
        AbstractC93734aB.A1N(c84793wtA00, 267235184257586L);
        c95214d3.A09(fbUserSession, new C30364EJw(c35958H8w, 4), new C34864Ggf(c35958H8w, 2), c84793wtA00, strA0W, C273418w.A0E(this.A01));
        return settableFutureA0f;
    }
}
