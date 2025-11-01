package com.facebook.messaging.composer.combinedexpression.plugins.buttons.entrypoint;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C24750yX;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class ExpressionEditorActionEntryPoint {
    public final FbUserSession A00;
    public final EBB A01;
    public final ThreadKey A02;

    public ExpressionEditorActionEntryPoint(FbUserSession fbUserSession, EBB ebb, ThreadKey threadKey) {
        C24750yX.A0G(ebb, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A01 = ebb;
        this.A02 = threadKey;
        this.A00 = fbUserSession;
    }
}
