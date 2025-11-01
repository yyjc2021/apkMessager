package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Map;

/* renamed from: X.60z */
/* loaded from: classes4.dex */
public final class C1279560z extends AnonymousClass797 {
    public final FbUserSession A00;

    public C1279560z(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC164377m3
    /* renamed from: A00 */
    public C61O Aid(ThreadKey threadKey) {
        C61O c61o;
        C24750yX.A0G(threadKey, 0);
        C61N c61n = (C61N) AbstractC29061Hl.A06(this.A00, 69020);
        synchronized (c61n) {
            Map map = c61n.A01;
            c61o = (C61O) map.get(threadKey);
            if (c61o == null) {
                c61o = new C61O((C61P) c61n.A00.A00.get());
                map.put(threadKey, c61o);
            }
        }
        return c61o;
    }
}
