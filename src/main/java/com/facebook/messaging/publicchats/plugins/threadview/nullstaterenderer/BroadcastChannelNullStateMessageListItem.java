package com.facebook.messaging.publicchats.plugins.threadview.nullstaterenderer;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC93734aB;
import p000X.C24119Bae;
import p000X.C24750yX;
import p000X.InterfaceC187048r6;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class BroadcastChannelNullStateMessageListItem {
    public static final C24119Bae A00(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6) {
        C24750yX.A0G(fbUserSession, 3);
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
        C24119Bae c24119Bae = new C24119Bae();
        c24119Bae.A00 = fbUserSession;
        c24119Bae.A01 = migColorSchemeA0m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24119Bae;
    }
}
