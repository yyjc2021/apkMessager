package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4HS */
/* loaded from: classes3.dex */
public final class C4HS {
    public static final C208089uI A00(Message message) {
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        C118265hN c118265hNBG0 = interfaceC22304AjR != null ? interfaceC22304AjR.BG0() : null;
        if (message.A04() != C2A9.A07 || c118265hNBG0 == null) {
            return null;
        }
        C209199wy c209199wy = new C209199wy((UserKey) AbstractC272018e.A05(66272));
        ImmutableList immutableListAZo = c118265hNBG0.AZo();
        C24750yX.A0C(immutableListAZo);
        c209199wy.A00(immutableListAZo);
        return new C208089uI(c209199wy);
    }
}
