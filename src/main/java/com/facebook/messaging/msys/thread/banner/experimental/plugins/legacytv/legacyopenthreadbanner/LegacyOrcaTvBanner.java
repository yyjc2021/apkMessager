package com.facebook.messaging.msys.thread.banner.experimental.plugins.legacytv.legacyopenthreadbanner;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class LegacyOrcaTvBanner {
    public final ThreadKey A00;
    public final FbUserSession A01;

    public LegacyOrcaTvBanner(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 2);
        this.A01 = fbUserSession;
        this.A00 = threadKey;
    }
}
