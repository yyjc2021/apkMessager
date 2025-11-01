package com.facebook.messaging.aibot.plugins.core.quickpromotion;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes5.dex */
public final class AISummoningThreadViewQPTriggerContextAttributes {
    public final C273418w A00;
    public final ThreadSummary A01;
    public final FbUserSession A02;

    public AISummoningThreadViewQPTriggerContextAttributes(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A01 = threadSummary;
        this.A00 = C273518x.A00(67762);
    }
}
