package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.Gvw */
/* loaded from: classes7.dex */
public final class C35621Gvw implements InterfaceC36352HPd {
    public final C273418w A00 = C273318u.A00(68277);

    @Override // p000X.InterfaceC36352HPd
    public EnumC32462FLe AEk(FbUserSession fbUserSession, NewMessageResult newMessageResult) {
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        C24750yX.A0I(fbUserSession, newMessageResult);
        Message message = newMessageResult.A01;
        UserKey userKeyA0R = ThreadKey.A0R(message.A0V);
        if (userKeyA0R != null) {
            this.A00.get();
            User userA00 = ((C48332Ba) C1C7.A05(fbUserSession, 65744)).A00(userKeyA0R);
            if ((userA00 == null || userA00.A0Z == null) && !C2A7.A0W(message) && (interfaceC22304AjR = message.A09) != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null) {
                C4GG it = c118265hNBG0.BGY().iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next.equals(C6GL.A0Q) || next.equals(C6GL.A0R)) {
                        break;
                    }
                }
            }
        }
        return EnumC32462FLe.A02;
    }

    @Override // p000X.InterfaceC36352HPd
    public String name() {
        return "InstantGameTabRule";
    }
}
