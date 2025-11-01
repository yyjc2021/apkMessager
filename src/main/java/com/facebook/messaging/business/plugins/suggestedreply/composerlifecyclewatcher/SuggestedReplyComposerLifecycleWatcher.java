package com.facebook.messaging.business.plugins.suggestedreply.composerlifecyclewatcher;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class SuggestedReplyComposerLifecycleWatcher {
    public final FbUserSession A00;

    @NeverInline
    public SuggestedReplyComposerLifecycleWatcher(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }
}
