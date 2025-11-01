package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.service.model.NewMessageResult;

/* renamed from: X.Gvx */
/* loaded from: classes7.dex */
public final class C35622Gvx implements InterfaceC36352HPd {
    public final String A00 = (String) AbstractC93754aD.A0l(66270);

    @Override // p000X.InterfaceC36352HPd
    public EnumC32462FLe AEk(FbUserSession fbUserSession, NewMessageResult newMessageResult) {
        C24750yX.A0G(newMessageResult, 1);
        Message message = newMessageResult.A01;
        C24750yX.A0C(message);
        return GHV.A00(message, this.A00) ? EnumC32462FLe.A08 : EnumC32462FLe.A02;
    }

    @Override // p000X.InterfaceC36352HPd
    public String name() {
        return "SelfSent";
    }
}
