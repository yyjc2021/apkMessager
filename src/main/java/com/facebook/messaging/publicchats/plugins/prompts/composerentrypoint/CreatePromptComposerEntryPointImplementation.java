package com.facebook.messaging.publicchats.plugins.prompts.composerentrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C24750yX;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class CreatePromptComposerEntryPointImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final EBB A02;
    public final ThreadSummary A03;

    public CreatePromptComposerEntryPointImplementation(Context context, FbUserSession fbUserSession, EBB ebb, ThreadSummary threadSummary) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(ebb, 3);
        C24750yX.A0G(fbUserSession, 4);
        this.A00 = context;
        this.A03 = threadSummary;
        this.A02 = ebb;
        this.A01 = fbUserSession;
    }
}
