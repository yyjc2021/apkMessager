package com.facebook.messaging.events.plugins.xma.bodyextra;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC165607oQ;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.InterfaceC22305AjS;

/* loaded from: classes5.dex */
public final class EventsXMABodyExtraImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final InterfaceC22305AjS A02;

    @NeverInline
    public EventsXMABodyExtraImplementation(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS) {
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = interfaceC22305AjS;
        this.A00 = fbUserSession;
        this.A01 = AbstractC165607oQ.A0O();
    }
}
