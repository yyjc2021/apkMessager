package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.610 */
/* loaded from: classes4.dex */
public final class AnonymousClass610 extends AnonymousClass797 {
    public final FbUserSession A00;

    public AnonymousClass610(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC164377m3
    public InterfaceC163977lN Aid(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        AbstractC272018e.A05(69030);
        FbUserSession fbUserSession = this.A00;
        C5O4 c5o4 = new C5O4(fbUserSession, threadKey, true);
        AbstractC272018e.A05(68740);
        return new C5Nu(c5o4, new C5OK(fbUserSession, threadKey), C6C3.A00);
    }
}
