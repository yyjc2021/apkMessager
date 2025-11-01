package com.facebook.messaging.forward.plugins.forward.messageindicator;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class MessageForwardIndicatorDecoration {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;

    @NeverInline
    public MessageForwardIndicatorDecoration(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = C273318u.A00(67537);
        this.A01 = C273318u.A00(68352);
    }
}
