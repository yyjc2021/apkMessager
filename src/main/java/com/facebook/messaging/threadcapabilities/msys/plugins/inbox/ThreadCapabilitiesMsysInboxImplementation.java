package com.facebook.messaging.threadcapabilities.msys.plugins.inbox;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC29061Hl;
import p000X.C18N;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes7.dex */
public final class ThreadCapabilitiesMsysInboxImplementation {
    public final C273418w A03;
    public final C273418w A04;
    public final FbUserSession A05;
    public final C273418w A01 = C273518x.A00(67028);
    public final C273418w A02 = C273518x.A00(16433);
    public ImmutableList A00 = C18N.A0c();

    public ThreadCapabilitiesMsysInboxImplementation(FbUserSession fbUserSession) {
        this.A05 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66406);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 16581);
    }
}
