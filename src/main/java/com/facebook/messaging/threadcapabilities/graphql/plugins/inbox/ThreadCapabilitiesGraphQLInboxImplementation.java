package com.facebook.messaging.threadcapabilities.graphql.plugins.inbox;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes3.dex */
public final class ThreadCapabilitiesGraphQLInboxImplementation {
    public ImmutableList A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final ScheduledExecutorService A03;

    @NeverInline
    public ThreadCapabilitiesGraphQLInboxImplementation(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A03 = (ScheduledExecutorService) C272118f.A01(16427);
        this.A02 = C273518x.A00(68236);
    }
}
