package com.facebook.rtc.plugins.calllifecycle.callsurfacelogger;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class CallSurfaceLoggingLifecycyle {
    public RtcCallStartParams A00;
    public final FbUserSession A01;

    public CallSurfaceLoggingLifecycyle(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
    }
}
