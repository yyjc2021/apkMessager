package com.facebook.messaging.pinnedmessages.plugins.production.sendercontextdecoration;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.C181488gO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class PinnedMessageSenderContext {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C181488gO A02;

    @NeverInline
    public PinnedMessageSenderContext(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = c181488gO;
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(68352);
    }
}
