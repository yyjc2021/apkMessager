package com.facebook.messaging.publicchats.broadcastchats.plugins.threadview.listenerhintcard;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165637oT;

/* loaded from: classes5.dex */
public final class PublicBroadcastChatListenerHintCardImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadSummary A02;
    public final MigColorScheme A03;

    public PublicBroadcastChatListenerHintCardImplementation(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, MigColorScheme migColorScheme) {
        AbstractC165637oT.A1P(fbUserSession, context, migColorScheme);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = migColorScheme;
        this.A02 = threadSummary;
    }
}
