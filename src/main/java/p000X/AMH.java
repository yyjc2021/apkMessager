package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes5.dex */
public final class AMH implements InterfaceC163217k5 {
    public final FbUserSession A00;

    public AMH(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC163217k5
    public InterfaceC164647mX CjJ(C6BA c6ba, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        if (interfaceC164647mX instanceof C113955Wf) {
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            if (abstractC187088rA.A0F) {
                AbstractC272018e.A05(148133);
                return abstractC187088rA;
            }
        }
        return interfaceC164647mX;
    }
}
