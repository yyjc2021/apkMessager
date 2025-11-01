package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.70V, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70V implements InterfaceC162997jj {
    public final ThreadKey A00;

    public C70V(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC162997jj
    public boolean BaR(FbUserSession fbUserSession, Capabilities capabilities) {
        return ((C8Ul) C272118f.A01(67939)).A00(this.A00, true);
    }
}
