package com.facebook.messaging.presence.plugins.typingindicator.composerlifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC90674Kz;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C186688qS;
import p000X.C24750yX;
import p000X.InterfaceC161447h8;

/* loaded from: classes5.dex */
public final class TypingIndicatorComposerLifecycleImplementation {
    public final FbUserSession A00;
    public final AbstractC90674Kz A01;
    public final InterfaceC161447h8 A02;
    public final C0K4 A03;

    public TypingIndicatorComposerLifecycleImplementation(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC161447h8 interfaceC161447h8) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(abstractC90674Kz, 2);
        C24750yX.A0G(interfaceC161447h8, 3);
        C24750yX.A0G(context, 4);
        this.A00 = fbUserSession;
        this.A01 = abstractC90674Kz;
        this.A02 = interfaceC161447h8;
        this.A03 = AnonymousClass016.A01(new C186688qS(36, context, this));
    }
}
