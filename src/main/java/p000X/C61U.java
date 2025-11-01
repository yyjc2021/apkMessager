package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.61U */
/* loaded from: classes4.dex */
public final class C61U extends AnonymousClass797 {
    public final FbUserSession A00;

    public C61U(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC164377m3
    public InterfaceC163977lN Aid(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        return ((C130026Ab) AbstractC29061Hl.A06(this.A00, 68488)).A00(threadKey);
    }
}
