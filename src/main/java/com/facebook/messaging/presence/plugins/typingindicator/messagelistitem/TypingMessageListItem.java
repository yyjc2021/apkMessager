package com.facebook.messaging.presence.plugins.typingindicator.messagelistitem;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C181708gt;
import p000X.C24750yX;
import p000X.C9L0;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC22329Ajq;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class TypingMessageListItem {
    public static final C9L0 A00(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, ThreadKey threadKey, InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0I(fbUserSession, threadKey);
        C181708gt c181708gt = (C181708gt) interfaceC22329Ajq;
        C24750yX.A0G(c181708gt, 2);
        C9L0 c9l0 = new C9L0();
        c9l0.A00 = fbUserSession;
        c9l0.A03 = c181708gt;
        c9l0.A01 = interfaceC187048r6;
        c9l0.A02 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9l0;
    }
}
