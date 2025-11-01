package com.facebook.messaging.composer.stax.plugins.core.lifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC90674Kz;
import p000X.C137226br;
import p000X.C24750yX;
import p000X.EBB;
import p000X.InterfaceC161447h8;
import p000X.InterfaceC161457h9;

/* loaded from: classes4.dex */
public final class StaxComposerLifecycleImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final AbstractC90674Kz A02;
    public final InterfaceC161447h8 A03;
    public final InterfaceC161457h9 A04;
    public final EBB A05;
    public final C137226br A06;

    public StaxComposerLifecycleImplementation(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9, EBB ebb) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(abstractC90674Kz, 2);
        C24750yX.A0G(ebb, 3);
        C24750yX.A0G(interfaceC161447h8, 4);
        C24750yX.A0G(interfaceC161457h9, 5);
        C24750yX.A0G(fbUserSession, 6);
        this.A00 = context;
        this.A02 = abstractC90674Kz;
        this.A05 = ebb;
        this.A03 = interfaceC161447h8;
        this.A04 = interfaceC161457h9;
        this.A01 = fbUserSession;
        this.A06 = (C137226br) abstractC90674Kz.A00(67384);
    }
}
