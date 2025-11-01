package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.61T */
/* loaded from: classes4.dex */
public final class C61T extends AnonymousClass797 {
    public final C273418w A00;
    public final FbUserSession A01;

    public C61T(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = C273518x.A00(67919);
    }

    @Override // p000X.InterfaceC164377m3
    public InterfaceC163977lN Aid(ThreadKey threadKey) {
        C6CC c6cc = (C6CC) this.A00.A00.get();
        FbUserSession fbUserSession = this.A01;
        return (InterfaceC163977lN) (c6cc.A02(fbUserSession) ? AbstractC29061Hl.A06(fbUserSession, 68527) : C112275Ns.A00);
    }
}
