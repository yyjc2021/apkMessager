package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.61S */
/* loaded from: classes4.dex */
public final class C61S implements InterfaceC164377m3 {
    public final C273418w A00;
    public final FbUserSession A01;

    public C61S(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = C273518x.A00(67762);
    }

    @Override // p000X.InterfaceC164377m3
    public HOV AXh(ThreadKey threadKey) {
        return (HOV) AbstractC272018e.A05(68730);
    }

    @Override // p000X.InterfaceC164377m3
    public InterfaceC163097jt AfB(ThreadKey threadKey) {
        return C6C7.A00;
    }

    @Override // p000X.InterfaceC164377m3
    public InterfaceC163977lN Aid(ThreadKey threadKey) {
        InterfaceC163977lN interfaceC163977lNA00;
        C24750yX.A0G(threadKey, 0);
        C34781ei c34781ei = (C34781ei) this.A00.A00.get();
        FbUserSession fbUserSession = this.A01;
        if (c34781ei.A1J(fbUserSession, threadKey)) {
            AbstractC272018e.A05(163990);
            interfaceC163977lNA00 = GFH.A00(FbInjector.A00(), fbUserSession, threadKey);
            C24750yX.A0F(interfaceC163977lNA00);
        } else {
            interfaceC163977lNA00 = C112275Ns.A00;
        }
        return interfaceC163977lNA00;
    }
}
