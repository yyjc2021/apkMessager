package com.facebook.messaging.tray.plugins.processor.unreachable;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;

/* loaded from: classes3.dex */
public final class UnreachableFilterProcessor {
    public final FbUserSession A00;

    @NeverInline
    public UnreachableFilterProcessor(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }
}
