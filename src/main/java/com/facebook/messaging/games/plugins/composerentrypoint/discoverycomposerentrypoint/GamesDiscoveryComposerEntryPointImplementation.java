package com.facebook.messaging.games.plugins.composerentrypoint.discoverycomposerentrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class GamesDiscoveryComposerEntryPointImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final EBB A03;
    public final ThreadSummary A04;
    public final MigColorScheme A05;
    public final Capabilities A06;

    public GamesDiscoveryComposerEntryPointImplementation(Context context, FbUserSession fbUserSession, EBB ebb, ThreadSummary threadSummary, MigColorScheme migColorScheme, Capabilities capabilities) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(ebb, 3);
        C24750yX.A0G(migColorScheme, 4);
        C24750yX.A0G(capabilities, 5);
        C24750yX.A0G(fbUserSession, 6);
        this.A00 = context;
        this.A04 = threadSummary;
        this.A03 = ebb;
        this.A05 = migColorScheme;
        this.A06 = capabilities;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(132786);
    }
}
