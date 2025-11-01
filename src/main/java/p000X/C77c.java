package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.sendlistener.event.SetSendListenerEvent;

/* renamed from: X.77c, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C77c implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final C4H5 A02;
    public final C0K4 A03;

    public C77c(FbUserSession fbUserSession, ThreadKey threadKey, C4H5 c4h5) {
        C24750yX.A0G(c4h5, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A02 = c4h5;
        this.A01 = threadKey;
        this.A00 = fbUserSession;
        this.A03 = AnonymousClass016.A00(C0RG.A01, new C186578qG(this, 44));
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnViewCreated")) {
            throw C18P.A0c(str);
        }
        C4H5 c4h5 = this.A02;
        C77d c77d = (C77d) this.A03.getValue();
        C24750yX.A0G(c77d, 0);
        c4h5.ARf(new SetSendListenerEvent(c77d));
    }
}
