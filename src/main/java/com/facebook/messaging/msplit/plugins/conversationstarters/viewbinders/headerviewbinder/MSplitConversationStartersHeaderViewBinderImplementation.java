package com.facebook.messaging.msplit.plugins.conversationstarters.viewbinders.headerviewbinder;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AnonymousClass338;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class MSplitConversationStartersHeaderViewBinderImplementation {
    public FbUserSession A00;

    public final AnonymousClass338 A00(MigColorScheme migColorScheme) {
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        AnonymousClass338 anonymousClass338 = new AnonymousClass338();
        anonymousClass338.A00 = fbUserSession;
        anonymousClass338.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass338;
    }
}
