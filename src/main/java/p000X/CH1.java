package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CH1 extends AnonymousClass797 {
    public FbUserSession A00;

    @Override // p000X.InterfaceC164377m3
    public InterfaceC163977lN Aid(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 2);
        C25855CGx c25855CGx = new C25855CGx();
        c25855CGx.A02 = threadKey;
        c25855CGx.A00 = fbUserSession;
        c25855CGx.A01 = C18N.A0L();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25855CGx;
    }
}
