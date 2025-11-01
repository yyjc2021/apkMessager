package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.NewMessageResult;

/* renamed from: X.Gvu */
/* loaded from: classes7.dex */
public final class C35619Gvu implements InterfaceC36352HPd {
    public C1Ae A00;
    public C273418w A01;

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r1.A00(r2) != false) goto L28;
     */
    @Override // p000X.InterfaceC36352HPd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC32462FLe AEk(FbUserSession fbUserSession, NewMessageResult newMessageResult) {
        C24750yX.A0I(fbUserSession, newMessageResult);
        Message message = newMessageResult.A01;
        ThreadKey threadKey = message.A0V;
        if (ECH.A0Q(this.A01).A00().A02()) {
            if (!ECH.A0Q(this.A01).A02(threadKey).A02()) {
                C89824Gw c89824Gw = (C89824Gw) AbstractC93754aD.A0m(this.A00, fbUserSession, 100456);
                if (message.A0V != null) {
                    if (!c89824Gw.A01(message)) {
                    }
                }
            }
            return EnumC32462FLe.A02;
        }
        return EnumC32462FLe.A07;
    }

    @Override // p000X.InterfaceC36352HPd
    public String name() {
        return "NotifySetRule";
    }
}
