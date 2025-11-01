package com.facebook.messaging.tray.plugins.processor.presencelimit;

import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes2.dex */
public final class LimitPresenceCountProcessor {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;

    public LimitPresenceCountProcessor(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = C273518x.A00(65608);
        this.A03 = C273518x.A00(83206);
        this.A01 = C273518x.A00(67977);
    }
}
