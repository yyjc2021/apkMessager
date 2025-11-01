package com.facebook.messaging.publicchats.plugins.seencount.messagewrapperdecoration;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.C181488gO;
import p000X.C24750yX;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public final class BroadcastChannelSeenCountMessageWrapper {
    public final FbUserSession A00;
    public final InterfaceC187048r6 A01;
    public final C181488gO A02;

    @NeverInline
    public BroadcastChannelSeenCountMessageWrapper(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        C24750yX.A0G(interfaceC187048r6, 2);
        this.A02 = c181488gO;
        this.A01 = interfaceC187048r6;
        this.A00 = fbUserSession;
    }
}
