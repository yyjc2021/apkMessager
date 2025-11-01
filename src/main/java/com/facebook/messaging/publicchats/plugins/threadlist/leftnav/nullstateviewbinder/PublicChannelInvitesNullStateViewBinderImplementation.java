package com.facebook.messaging.publicchats.plugins.threadlist.leftnav.nullstateviewbinder;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AnonymousClass339;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class PublicChannelInvitesNullStateViewBinderImplementation {
    public FbUserSession A00;

    public final AnonymousClass339 A00(MigColorScheme migColorScheme) {
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        AnonymousClass339 anonymousClass339 = new AnonymousClass339();
        anonymousClass339.A00 = fbUserSession;
        anonymousClass339.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass339;
    }
}
