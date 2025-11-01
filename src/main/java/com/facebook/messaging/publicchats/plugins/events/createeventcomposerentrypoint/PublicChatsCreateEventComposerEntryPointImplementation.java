package com.facebook.messaging.publicchats.plugins.events.createeventcomposerentrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.C24750yX;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class PublicChatsCreateEventComposerEntryPointImplementation {
    public final Context A00;
    public final EBB A01;
    public final ThreadSummary A02;
    public final MigColorScheme A03;
    public final FbUserSession A04;

    public PublicChatsCreateEventComposerEntryPointImplementation(Context context, FbUserSession fbUserSession, EBB ebb, ThreadSummary threadSummary, MigColorScheme migColorScheme) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(ebb, 4);
        C24750yX.A0G(migColorScheme, 5);
        this.A04 = fbUserSession;
        this.A00 = context;
        this.A02 = threadSummary;
        this.A01 = ebb;
        this.A03 = migColorScheme;
    }
}
